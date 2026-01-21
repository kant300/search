package com.example.search.Service;

import com.example.search.DTO.GuestDTO;
import com.example.search.Entity.GuestEntity;
import com.example.search.Repository.GuestRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GuestService {


    @Value("${paging.pageItem-limit}")//환경변수에 저장된 상수값
    int pageLimit;
    private final GuestRepository guestRepository;
    private final ModelMapper modelMapper;

    //1. 전체조회(구분, 키워드, 페이즈를 이용해서 조회)
    //구분 - s(제목), c(내용), u(사용자), sc(제목과 내용), scu(제목,내용,사용자)
    public Page<GuestDTO> listGuest(String type, String keyword, Pageable pageable){
        //1. 페이지정보 만들기
        int currentPage = pageable.getPageNumber()-1;
        Pageable guestPage = PageRequest.of(
                currentPage,//조회할 페이지
                pageLimit,//페이지를 구성하는 항목수
                Sort.by(Sort.Direction.DESC, "id")//정렬(최신순)
        );
        //조회할 데이터를 저장할 변수
        Page<GuestEntity> guestEntities;

        if(type.equals("s") && keyword != null){//구분이 제목이고 검색어가 존재하면
            guestEntities = guestRepository.findBySubjectContaining(keyword, guestPage);
        } else if (type.equals("c") && keyword != null) {
            guestEntities = guestRepository.findByContentContaining(keyword, guestPage);
        } else if (type.equals("u") && keyword != null) {
            guestEntities = guestRepository.findByUserNameContaining(keyword, guestPage);
        } else if (type.equals("sc") && keyword != null) {
            guestEntities = guestRepository.findBySubjectContainingOrContentContaining(keyword, keyword, guestPage);
        } else if (type.equals("scu") && keyword != null) {
            guestEntities = guestRepository.findBySubjectContainingOrContentContainingOrUserNameContaining(keyword, keyword, keyword, guestPage);
        }else{//해당 조건이 없으면 모든 데이터를 조회
            guestEntities = guestRepository.findAll(guestPage);
        }

        //람다식(->) 결과값-> 다른메소드 전달->결과를 받아서 처리 ====> 단순화
        Page<GuestDTO> guestDTOS = guestEntities.map(data -> modelMapper.map(data, GuestDTO.class));

        return guestDTOS;


    }
    //2. 개별조회(조회할 id를 받아서
    public GuestDTO readGuest(Long id){
        Optional<GuestEntity> guest = guestRepository.findById(id);
        GuestDTO guestDTO = modelMapper.map(guest, GuestDTO.class);
        return guestDTO;
    }
    //3. 삽입(DTO를 받아서 Entity로 변환후 저장)
    public void insertGuest(GuestDTO guestDTO){
        GuestEntity guestEntity = modelMapper.map(guestDTO, GuestEntity.class);
        guestRepository.save(guestEntity);
        //guestRepository.save(modelMapper.map(guestDTO, GuestEntity.class));

    }
    //4. 수정(DTO를 받아서 해당 id가 존재하면 Entity로 변환후 저장)
    public void updateGuest(GuestDTO guestDTO){
        Optional<GuestEntity> guest = guestRepository.findById(guestDTO.getId());
        if(guest.isPresent()){
            GuestEntity guestEntity = modelMapper.map(guestDTO, GuestEntity.class);
            guestRepository.save(guestEntity);
        }

    }
    //5. 삭제
    public void deleteGuest(Long id){
        guestRepository.deleteById(id);
    }
}

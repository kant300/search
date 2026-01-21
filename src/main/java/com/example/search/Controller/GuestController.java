package com.example.search.Controller;

import com.example.search.DTO.GuestDTO;
import com.example.search.DTO.PageInfoDTO;
import com.example.search.Service.GuestService;
import com.example.search.Util.PageInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class GuestController {
    private final GuestService guestService;
    private final PageInfo pageInfo;
    //1. 전체조회
    //검색구분과 검색어, 페이지를 받아서 서비스에 해당 검색에 데이터를 읽어서 html에 전달
    //구분, 검색어, 페이지값이 없으면 서비스에서 오류가 발생=>방지하기 위해 초기값을 반드시 지정
    @GetMapping("/list")
    public String listForm(@PageableDefault(page=1) Pageable pageable,
                           @RequestParam(value = "type", defaultValue = "") String type,
                           @RequestParam(value = "keyword", defaultValue = "")String keyword, Model model){
        Page<GuestDTO> guestDTOS = guestService.listGuest(type,keyword,pageable);
        PageInfoDTO pageInfoDTO = pageInfo.getPageInfo(guestDTOS);

        model.addAttribute("guestDTO", guestDTOS);
        model.addAttribute("pageInfoDTO", pageInfoDTO);
        model.addAttribute("type", type);//이전에 사용한 분류와 검색어를 유지
        model.addAttribute("keyword", keyword);
        return "guest/list";
    }
    //2. 개별조회
    //번호를 받아서 서비스에 전달해서 해당데이터를 받아서 html로 이동
    @GetMapping("/read")
    public String readForm(Long id, Model model){
        GuestDTO guestDTO = guestService.readGuest(id);
        model.addAttribute("guestDTO", guestDTO);
        return "guest/detail";
    }

    //3. 삽입 : 삽입페이지로 이동
    //입력받은 DTO를 서비스에 전달해서 이동
    @GetMapping("/insert")
    public String insertForm(){
        return "guest/insert";
    }

    @PostMapping("/insert")
    public String insertProc(GuestDTO guestDTO){
        guestService.insertGuest(guestDTO);
        return  "redirect:/list";
    }
    //4. 수정
    @GetMapping("/update")
    public String updateForm(Long id, Model model){
        GuestDTO guestDTO = guestService.readGuest(id);
        model.addAttribute("guestDTO",guestDTO);
        return  "guest/update";
    }
    @PostMapping("/update")
    public String updateProc(GuestDTO guestDTO){
        guestService.updateGuest(guestDTO);

        return  "redirect:/list";
    }
    //5. 삭제
    @GetMapping("/delete")
    public String deleteProc(Long id){
        guestService.deleteGuest(id);
        return  "redirect:/list";

    }

}

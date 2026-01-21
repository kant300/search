package com.example.search.Repository;

import com.example.search.Entity.GuestEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GuestRepository extends
        JpaRepository<GuestEntity, Long> {
    //findAll() : 모두 검색(기본제공)
    //키워드에 문자열이 제목(Subject)에 포함된 데이터를 조회
    Page<GuestEntity> findBySubjectContaining(String keyword, Pageable pageable);
    //키워드에 문자열이 내용(Content)에 포함된 데이터를 조회
    Page<GuestEntity> findByContentContaining(String keyword, Pageable pageable);
    //키워드에 문자열이 작성자(UserName)에 포함된 데이터를 조회
    Page<GuestEntity> findByUserNameContaining(String keyword, Pageable pageable);
    //키워드에 문자열이 제목 또는 내용이 있으면 데이터를 조회
    Page<GuestEntity> findBySubjectContainingOrContentContaining(String keyword1, String keyword2,Pageable pageable);
    //키워드에 문자열이 제목 또는 내용 또는 작성자가 있으면 데이터를 조회
    Page<GuestEntity> findBySubjectContainingOrContentContainingOrUserNameContaining(String keyword1, String keyword2, String keyword3,Pageable pageable);

}

//1. 데이터베이스 SQL문 메소드 구현(Entity에 Column에 name으로 구성)
//2. JPQL을 이용해서 메소드 구현(Entity에 변수명으로 구성)
//3. JPA를 이용해서 메소드 구현(JPA에 제공하는 방언으로 구성)

//메소드명 명명법
//findBy, readBy, getBy, queryBy, searchBy    목적By사용할 변수명

//키워드
//And(그리고), Or(또는), Between(사이에, 범위), LessThen(<), GreaterThan(>)

//종결자키워드
//OrderBy(정렬), First(첫번째값), IgnoreCase(대소문자 무시)

//문자열의 =는 Like연산자(Equal)
//포함 : Containㅑㅜㅎ

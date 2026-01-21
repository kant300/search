package com.example.search.Entity;

import jakarta.persistence.*;
import lombok.*;

//방명록 테이블
@Table(name="guest")
@Entity
@Getter @Setter
@ToString @Builder
@AllArgsConstructor @NoArgsConstructor
public class GuestEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;            //번호
    @Column(name = "subject", nullable = false, length = 30)
    private String subject;     //제목
    @Column(name = "content", length = 100)
    private String content;     //내용
    @Column(name = "userName", length = 20)
    private String userName;    //작성자
}

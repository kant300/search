package com.example.search.DTO;

import jakarta.persistence.Column;
import lombok.*;

import java.time.LocalDateTime;

@Getter @Setter
@ToString @Builder
@AllArgsConstructor @NoArgsConstructor
public class GuestDTO {
    private Long id;                 //번호
    private String subject;          //제목
    private String content;          //내용
    private String userName;         //작성자
    private LocalDateTime modDate;   //수정날찌

}

package msd.javaprogram.Blog_App.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CommentsDto {
    private Long id;
    private String content;
    private String author;
    private LocalDateTime createdAt;
}

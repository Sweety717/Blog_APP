package msd.javaprogram.Blog_App.mapper;

import msd.javaprogram.Blog_App.dto.CommentsDto;
import msd.javaprogram.Blog_App.entity.Comments;
import msd.javaprogram.Blog_App.entity.Post;

public final class CommentsMapper {
    private CommentsMapper(){}

    public static CommentsDto toDto(Comments entity){
        if(entity == null) return null;
        return CommentsDto.builder()
                .id(entity.getId())
                .content(entity.getContent())
                .author(entity.getAuthor())
                .createdAt(entity.getCreatedAt())
                .build();
    }

    public static Comments toEntity(CommentsDto dto){
        if(dto == null) return null;

        return Comments.builder()
                .id(dto.getId())
                .content(dto.getContent())
                .author(dto.getAuthor())
                .build();
    }
}

package msd.javaprogram.Blog_App.mapper;

import msd.javaprogram.Blog_App.dto.PostDto;
import msd.javaprogram.Blog_App.entity.Post;

import java.util.stream.Collectors;

public final class PostMapper {
    private PostMapper(){}
    public static PostDto toDto(Post entity){
        if(entity == null) return null;
        return PostDto.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .content(entity.getContent())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .comments(entity.getComments().stream().map(CommentsMapper::toDto).collect(Collectors.toList()))
                .build();
    }

    public static Post toEntity(PostDto dto){
        if(dto == null) return null;

        return Post.builder()
                .id(dto.getId())
                .title(dto.getTitle())
                .content(dto.getContent())
                .build();
    }
}

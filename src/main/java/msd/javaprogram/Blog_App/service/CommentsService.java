package msd.javaprogram.Blog_App.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import msd.javaprogram.Blog_App.dto.CommentsDto;
import msd.javaprogram.Blog_App.entity.Comments;
import msd.javaprogram.Blog_App.entity.Post;
import msd.javaprogram.Blog_App.mapper.CommentsMapper;
import msd.javaprogram.Blog_App.repositories.CommentsRepo;
import msd.javaprogram.Blog_App.repositories.PostRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CommentsService {
    private final PostRepo postRepo;
    private final CommentsRepo commentsRepo;

    public CommentsDto addComment(Long PostId , CommentsDto dto){
        Post post = postRepo.findById(PostId).orElseThrow(() -> new RuntimeException("No post found"));
        Comments comments = CommentsMapper.toEntity(dto);
        comments.setPost(post);

        Comments saved = commentsRepo.save(comments);
        return CommentsMapper.toDto(saved);
    }

    public List<CommentsDto> listByPost(Long PostId){
        return commentsRepo.findByPostId(PostId).stream().map(CommentsMapper::toDto).toList();
    }

    public void delete(Long id){
        commentsRepo.deleteById(id);
    }
}

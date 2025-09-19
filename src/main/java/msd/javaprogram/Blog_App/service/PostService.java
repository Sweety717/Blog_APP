package msd.javaprogram.Blog_App.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import msd.javaprogram.Blog_App.dto.PostDto;
import msd.javaprogram.Blog_App.entity.Post;
import msd.javaprogram.Blog_App.mapper.PostMapper;
import msd.javaprogram.Blog_App.repositories.PostRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PostService {
    private final PostRepo postRepo;

    public PostDto create (PostDto dto){
        Post saved = postRepo.save(PostMapper.toEntity(dto));
        return PostMapper.toDto(saved);
    }

    public List<PostDto> list(){
        return postRepo.findAll().stream().map(PostMapper::toDto).toList();
    }

    public PostDto getById(Long id){
        return postRepo.findById(id).map(PostMapper::toDto).orElseThrow(() -> new RuntimeException("Post not found"));

    }

    public PostDto update(Long id , PostDto dto){
        Post existing = postRepo.findById(id).orElseThrow(() -> new RuntimeException("Post not found"));
        existing.setTitle(dto.getTitle());
        existing.setContent(dto.getContent());
        return PostMapper.toDto(existing);
    }

    public void delete(Long id){
        postRepo.deleteById(id);
    }

    public List<PostDto> search(String keyword){
        return postRepo.findByTitleContainingIgnoreCase(keyword)
                .stream().map(PostMapper::toDto).toList();
    }
}

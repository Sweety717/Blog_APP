package msd.javaprogram.Blog_App.controller;

import lombok.RequiredArgsConstructor;
import msd.javaprogram.Blog_App.dto.PostDto;
import msd.javaprogram.Blog_App.service.PostService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/posts")
public class PostController {
    private final PostService postService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PostDto create(@RequestBody PostDto dto){
        return postService.create(dto);
    }
    @GetMapping
    public List<PostDto> list(){
        return postService.list();
    }

    @GetMapping("/{id}")
    public PostDto getById(@PathVariable Long id){
        return postService.getById(id);
    }

    @PutMapping("/{id}")
    public PostDto update(@PathVariable Long id ,@RequestBody PostDto dto){
        return postService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
        postService.delete(id);
    }
    @GetMapping("/search")
    public List<PostDto> search(@RequestParam String keyword){
        return postService.search(keyword);
    }

}

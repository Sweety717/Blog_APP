package msd.javaprogram.Blog_App.controller;

import lombok.RequiredArgsConstructor;
import msd.javaprogram.Blog_App.dto.CommentsDto;
import msd.javaprogram.Blog_App.service.CommentsService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class CommentsController {

    private final CommentsService commentsService;
    @PostMapping("/{postId}/comments")
    @ResponseStatus(HttpStatus.CREATED)
    public CommentsDto addComment(@PathVariable Long PostId , @RequestBody CommentsDto dto){
        return commentsService.addComment(PostId , dto);
    }
     @GetMapping("/{postId}/comments")
    public List<CommentsDto> listComments(@PathVariable Long PostId){
        return commentsService.listByPost(PostId);
    }

    @DeleteMapping("/comments/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteComments( @PathVariable Long id){
        commentsService.delete(id);
    }
}

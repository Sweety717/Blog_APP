package msd.javaprogram.Blog_App.repositories;

import msd.javaprogram.Blog_App.entity.Comments;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentsRepo extends JpaRepository<Comments , Long> {
    List<Comments>findByPostId(Long postId);
}

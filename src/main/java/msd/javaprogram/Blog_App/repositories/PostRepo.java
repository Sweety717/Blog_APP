package msd.javaprogram.Blog_App.repositories;

import msd.javaprogram.Blog_App.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepo  extends JpaRepository<Post ,Long> {
    List<Post> findByTitleContainingIgnoreCase(String keyword);

}

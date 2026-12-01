package com.joaquimlcbfranco.blog_backend.posts.port;

import com.joaquimlcbfranco.blog_backend.posts.domain.Post;
import java.util.List;


public interface PostRepository {
    List<Post> findAll();

    Post save(Post post);
}

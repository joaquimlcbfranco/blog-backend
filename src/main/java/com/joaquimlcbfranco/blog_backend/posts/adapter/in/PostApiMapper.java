package com.joaquimlcbfranco.blog_backend.posts.adapter.in;

import com.example.blog.api.model.PostRequest;
import com.example.blog.api.model.PostResponse;
import com.joaquimlcbfranco.blog_backend.posts.domain.Post;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class PostApiMapper {

    public Post fromRequest(UUID id, PostRequest request) {
        return new Post(id, request.getTitle(), request.getDescription(), null, null);
    }

    public Post fromRequest(PostRequest request) {
        return new Post(null, request.getTitle(), request.getDescription(), null, null);
    }

    public PostResponse toResponse(Post post) {
        PostResponse response = new PostResponse();
        response.setId(post.id());
        response.setTitle(post.title());
        response.setDescription(post.description());

        return response;
    }
}

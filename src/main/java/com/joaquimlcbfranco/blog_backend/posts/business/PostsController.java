package com.joaquimlcbfranco.blog_backend.posts.business;

import com.example.blog.api.PostsApi;
import com.example.blog.api.model.PostRequest;
import com.example.blog.api.model.PostResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PostsController implements PostsApi {

    @Override
    public ResponseEntity<Void> createPost(@Valid PostRequest postRequest) {
        return null;
    }

    @Override
    public ResponseEntity<List<PostResponse>> getAllPosts() {
        return ResponseEntity.notFound().build();
    }

    @Override
    public ResponseEntity<PostResponse> getPost(Integer integer) {
        return null;
    }

    @Override
    public ResponseEntity<Void> updatePost(Integer integer, @Valid PostRequest postRequest) {
        return null;
    }
}

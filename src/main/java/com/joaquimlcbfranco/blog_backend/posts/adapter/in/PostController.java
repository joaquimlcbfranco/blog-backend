package com.joaquimlcbfranco.blog_backend.posts.adapter.in;

import com.example.blog.api.PostsApi;
import com.example.blog.api.model.PostRequest;
import com.example.blog.api.model.PostResponse;
import com.joaquimlcbfranco.blog_backend.posts.domain.Post;
import com.joaquimlcbfranco.blog_backend.posts.domain.PostService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PostController implements PostsApi {

    private final PostService postService;
    private final PostApiMapper postApiMapper;

    public PostController(PostService postService, PostApiMapper postApiMapper) {
        this.postService = postService;
        this.postApiMapper = postApiMapper;
    }

    @Override
    public ResponseEntity<PostResponse> createPost(@Valid PostRequest postRequest) {
        Post created = this.postService.createPost(this.postApiMapper.fromRequest(postRequest));

        return ResponseEntity.created(URI.create("/posts/%s".formatted(created.id())))
                .body(this.postApiMapper.toResponse(created));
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
    public ResponseEntity<PostResponse> updatePost(Integer integer, @Valid PostRequest postRequest) {
        return null;
    }
}

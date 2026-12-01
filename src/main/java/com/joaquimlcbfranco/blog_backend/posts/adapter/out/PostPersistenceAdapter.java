package com.joaquimlcbfranco.blog_backend.posts.adapter.out;

import com.joaquimlcbfranco.blog_backend.posts.domain.Post;
import com.joaquimlcbfranco.blog_backend.posts.port.PostRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PostPersistenceAdapter implements PostRepository {

    private final PostPersistenceMapper postPersistenceMapper;
    private final PostJpaRepository postJpaRepository;

    public PostPersistenceAdapter(PostPersistenceMapper postPersistenceMapper, PostJpaRepository postJpaRepository) {
        this.postPersistenceMapper = postPersistenceMapper;
        this.postJpaRepository = postJpaRepository;
    }

    @Override
    public List<Post> findAll() {
        return List.of();
    }

    @Override
    public Post save(Post post) {
        PostBE entity = postPersistenceMapper.toEntity(post);

        return postPersistenceMapper.fromEntity(this.postJpaRepository.save(entity));
    }
}

package com.joaquimlcbfranco.blog_backend.posts.adapter.out;

import com.joaquimlcbfranco.blog_backend.posts.domain.Post;
import org.springframework.stereotype.Component;

@Component
public class PostPersistenceMapper {

    public Post fromEntity(PostBE entity) {
        return new Post(
                entity.getId(),
                entity.getTitle(),
                entity.getDescription(),
                entity.getChangedBy(),
                entity.getChangedAt());
    }

    public PostBE toEntity(Post post) {
        PostBE entity = new PostBE();
        if (post.id() != null) {
            entity.setId(post.id());
        }
        entity.setTitle(post.title());
        entity.setDescription(post.description());
        entity.setChangedBy(post.changedBy());
        entity.setChangedAt(post.changedAt());

        return entity;
    }
}

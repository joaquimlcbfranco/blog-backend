package com.joaquimlcbfranco.blog_backend.posts.adapter.out;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostJpaRepository extends JpaRepository<PostBE, UUID> {}

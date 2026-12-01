package com.joaquimlcbfranco.blog_backend.posts.domain;

import java.time.LocalDateTime;

public record Post(Long id, String title, String description, String changedBy, LocalDateTime changedAt) {}

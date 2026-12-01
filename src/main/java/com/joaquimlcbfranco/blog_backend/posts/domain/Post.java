package com.joaquimlcbfranco.blog_backend.posts.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public record Post(UUID id, String title, String description, String changedBy, LocalDateTime changedAt) {}

package com.gardc.articlesys.dto;

import com.gardc.articlesys.model.Comment;

import java.time.LocalDateTime;

public record CommentResponse(Long id, Long articleId, Long authorId, String authorUsername, String text, LocalDateTime createdAt, LocalDateTime updatedAt) {

    public static CommentResponse from(Comment comment) {
        return new CommentResponse(
                comment.getId(),
                comment.getArticle().getId(),
                comment.getAuthor().getId(),
                comment.getAuthor().getUsername(),
                comment.getText(),
                comment.getCreatedAt(),
                comment.getUpdatedAt()
        );
    }
}

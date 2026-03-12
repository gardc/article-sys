package com.gardc.articlesys.dto;

import com.gardc.articlesys.model.AccessRight;
import com.gardc.articlesys.model.Article;

import java.time.LocalDateTime;
import java.util.List;

public record ArticleResponse(
        Long id,
        Long authorId,
        String authorUsername,
        String text,
        List<TagResponse> tags,
        AccessRight requiredAccess,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        int commentCount
) {

    public static ArticleResponse from(Article article, int commentCount) {
        return new ArticleResponse(
                article.getId(),
                article.getAuthor().getId(),
                article.getAuthor().getUsername(),
                article.getText(),
                article.getTags().stream().map(TagResponse::from).toList(),
                article.getRequiredAccess(),
                article.getCreatedAt(),
                article.getUpdatedAt(),
                commentCount
        );
    }
}

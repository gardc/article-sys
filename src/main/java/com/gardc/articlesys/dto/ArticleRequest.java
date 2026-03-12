package com.gardc.articlesys.dto;

import com.gardc.articlesys.model.AccessRight;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

public record ArticleRequest(
        @NotNull Long authorId,
        @NotBlank String text,
        Set<Long> tagIds,
        @NotNull AccessRight requiredAccess
) {}

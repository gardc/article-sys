package com.gardc.articlesys.dto;

import com.gardc.articlesys.model.TagType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TagRequest(
        @NotBlank String name,
        @NotNull TagType type
) {}

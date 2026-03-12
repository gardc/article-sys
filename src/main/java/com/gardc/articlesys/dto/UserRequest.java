package com.gardc.articlesys.dto;

import com.gardc.articlesys.model.AccessRight;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRequest(
        @NotBlank String username,
        @NotBlank @Email String email,
        AccessRight accessRight
) {}

package com.biblioteca.biblioteca_api.domain.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegisterDTO(
        @NotBlank
        String login,

        @NotBlank
        String password,

        @NotNull
        UserRole role
) {
}

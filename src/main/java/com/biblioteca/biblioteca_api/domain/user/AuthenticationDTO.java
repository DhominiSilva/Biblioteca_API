package com.biblioteca.biblioteca_api.domain.user;

public record AuthenticationDTO(String login, String password, UserRole role) {
}

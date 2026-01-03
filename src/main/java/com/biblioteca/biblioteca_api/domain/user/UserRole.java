package com.biblioteca.biblioteca_api.domain.user;

import lombok.Getter;
import lombok.Setter;

@Getter
public enum UserRole {

    ADMIN("admin"),
    USER("user");

    private String role;

    private UserRole(String role) {
        this.role = role;
    }

}

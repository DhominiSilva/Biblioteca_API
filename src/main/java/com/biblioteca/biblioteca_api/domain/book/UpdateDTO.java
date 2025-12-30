package com.biblioteca.biblioteca_api.domain.book;

import jakarta.validation.constraints.NotNull;

public record UpdateDTO(@NotNull Long id, String titulo, String autor, String isbn, Integer anoPublicacao, String editora, String categoria) {

}

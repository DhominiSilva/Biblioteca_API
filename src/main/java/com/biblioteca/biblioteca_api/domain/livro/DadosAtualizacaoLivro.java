package com.biblioteca.biblioteca_api.domain.livro;

import jakarta.validation.constraints.NotNull;

public record DadosAtualizacaoLivro(@NotNull Long id, String titulo, String autor, String isbn, Integer anoPublicacao, String editora, String categoria) {

}

package com.biblioteca.biblioteca_api.domain.livro;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DadosCadastroLivro(

        @NotBlank
        String titulo,

        @NotBlank
        String autor,

        @NotBlank
        String isbn,

        @NotNull
        int anoPublicacao,

        @NotBlank
        String editora,

        @NotBlank
        String categoria

){
}

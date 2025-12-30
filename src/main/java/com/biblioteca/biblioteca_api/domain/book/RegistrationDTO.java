package com.biblioteca.biblioteca_api.domain.book;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegistrationDTO(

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

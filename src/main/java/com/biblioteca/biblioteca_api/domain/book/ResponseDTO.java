package com.biblioteca.biblioteca_api.domain.book;

import java.time.LocalDate;

public record ResponseDTO(Long id, String titulo, String autor, String isbn, int anoPublicacao, String editora, String categoria, Boolean disponivel, LocalDate dataCadastro){

    public ResponseDTO(Book book) {
        this(book.getId(), book.getTitulo(), book.getAutor(), book.getIsbn(), book.getAnoPublicacao(), book.getEditora(), book.getCategoria(), book.getDisponivel(), book.getDataCadastro());
    }

}

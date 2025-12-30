package com.biblioteca.biblioteca_api.domain.book;

public record ListingDTO(Long id, String titulo, String autor, int anoPublicacao, String editora, String categoria, Boolean disponivel) {

    public ListingDTO(Book book) {
        this(book.getId(), book.getTitulo(), book.getAutor(), book.getAnoPublicacao(), book.getEditora(), book.getCategoria(), book.getDisponivel());
    }
}

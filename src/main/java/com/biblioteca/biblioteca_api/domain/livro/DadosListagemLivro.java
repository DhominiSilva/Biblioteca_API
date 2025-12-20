package com.biblioteca.biblioteca_api.domain.livro;

import java.time.LocalDate;

public record DadosListagemLivro(Long id, String titulo, String autor, int anoPublicacao, String editora, String categoria, Boolean disponivel) {

    public DadosListagemLivro(Livro livro) {
        this(livro.getId(), livro.getTitulo(), livro.getAutor(), livro.getAnoPublicacao(), livro.getEditora(), livro.getCategoria(), livro.getDisponivel());
    }
}

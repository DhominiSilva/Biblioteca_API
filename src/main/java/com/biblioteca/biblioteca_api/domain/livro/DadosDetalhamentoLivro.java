package com.biblioteca.biblioteca_api.domain.livro;

import java.time.LocalDate;

public record DadosDetalhamentoLivro(Long id, String titulo, String autor, String isbn, int anoPublicacao, String editora, String categoria, Boolean disponivel, LocalDate dataCadastro){

    public DadosDetalhamentoLivro(Livro livro) {
        this(livro.getId(), livro.getTitulo(), livro.getAutor(), livro.getIsbn(), livro.getAnoPublicacao(), livro.getEditora(), livro.getCategoria(), livro.getDisponivel(), livro.getDataCadastro());
    }

}

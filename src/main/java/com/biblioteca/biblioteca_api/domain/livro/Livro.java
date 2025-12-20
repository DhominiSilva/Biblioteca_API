package com.biblioteca.biblioteca_api.domain.livro;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Table(name = "livro")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Livro {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String autor;
    private String isbn;
    private int anoPublicacao;
    private String editora;
    private String categoria;
    private Boolean disponivel;
    private LocalDate dataCadastro;
    private Boolean ativo;

    public Livro(DadosCadastroLivro dados) {
        this.titulo = dados.titulo();
        this.autor = dados.autor();
        this.isbn = dados.isbn();
        this.anoPublicacao = dados.anoPublicacao();
        this.editora = dados.editora();
        this.categoria = dados.categoria();
        this.disponivel = true;
        this.dataCadastro = LocalDate.now();
        this.ativo = true;
    }

    public void excluir(){
        this.ativo = false;
    }


    public void atualizar(DadosAtualizacaoLivro dados){
        if(dados.titulo() != null && !dados.titulo().isBlank()){
            this.titulo = dados.titulo();
        }

        if(dados.autor() != null && !dados.autor().isBlank()){
            this.autor = dados.autor();
        }

        if(dados.isbn() != null && !dados.isbn().isBlank()){
            this.isbn = dados.isbn();
        }

        if (dados.anoPublicacao() != null && dados.anoPublicacao() > 1000) {
            this.anoPublicacao = dados.anoPublicacao();
        }

        if(dados.editora() != null && !dados.editora().isBlank()) {
            this.editora = dados.editora();
        }

        if(dados.categoria() != null && !dados.categoria().isBlank()) {
            this.categoria = dados.categoria();
        }

    }

}

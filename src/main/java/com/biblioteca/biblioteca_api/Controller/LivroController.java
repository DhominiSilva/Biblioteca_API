package com.biblioteca.biblioteca_api.Controller;

import com.biblioteca.biblioteca_api.domain.livro.DadosCadastroLivro;
import com.biblioteca.biblioteca_api.domain.livro.DadosDetalhamentoLivro;
import com.biblioteca.biblioteca_api.domain.livro.Livro;
import com.biblioteca.biblioteca_api.domain.livro.LivroRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/livro")
public class LivroController {

    @Autowired
    private LivroRepository repository;

    @PostMapping
    @Transactional
    public ResponseEntity<DadosDetalhamentoLivro> cadastrar(@RequestBody @Valid DadosCadastroLivro dados, UriComponentsBuilder uriBuilder){
        var livro = new Livro(dados);
        repository.save(livro);

        var uri = uriBuilder.path("/livro/{id}").buildAndExpand(livro.getId()).toUri();
        return ResponseEntity.created(uri).body(new DadosDetalhamentoLivro(livro));
    }

}

package com.biblioteca.biblioteca_api.Controller;

import com.biblioteca.biblioteca_api.domain.livro.*;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/livro")
public class LivroController {

    @Autowired
    private LivroRepository repository;

    // cadastrar um novo livro no banco
    @PostMapping
    @Transactional
    public ResponseEntity<DadosDetalhamentoLivro> cadastrar(@RequestBody @Valid DadosCadastroLivro dados, UriComponentsBuilder uriBuilder){
        var livro = new Livro(dados);
        repository.save(livro);

        var uri = uriBuilder.path("/livro/{id}").buildAndExpand(livro.getId()).toUri();
        return ResponseEntity.created(uri).body(new DadosDetalhamentoLivro(livro));
    }

    // Prioriza a lista de acordo com a disponibilidade dele e é ordenada pelo título.
    @GetMapping
    public ResponseEntity<Page<DadosListagemLivro>> listar(@PageableDefault(size = 10, sort = {"disponivel", "titulo"})Pageable paginacao){
        var pagina = repository.findAllByAtivoTrue(paginacao).map(DadosListagemLivro::new);
        return ResponseEntity.ok(pagina);
    }

    // Atualiza alguma valor no BD
    @PutMapping
    @Transactional
    public ResponseEntity<DadosDetalhamentoLivro> atualizar(@RequestBody @Valid DadosAtualizacaoLivro dados){
        var livro = repository.getReferenceById(dados.id());
        livro.atualizar(dados);
        return ResponseEntity.ok(new DadosDetalhamentoLivro(livro));
    }

    //exclui o livro com id informado
    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity excluir(@PathVariable Long id){
        var livro = repository.getReferenceById(id);
        livro.excluir();
        return ResponseEntity.noContent().build();
    }

}

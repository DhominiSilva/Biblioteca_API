package com.biblioteca.biblioteca_api.Controller;

import com.biblioteca.biblioteca_api.domain.book.*;
import com.biblioteca.biblioteca_api.domain.repository.BookRepository;
import com.biblioteca.biblioteca_api.service.book.RentService;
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
public class BookController {

    @Autowired
    private BookRepository repository;

    @Autowired
    private RentService rentService;

    // cadastrar um novo livro no banco
    @PostMapping
    @Transactional
    public ResponseEntity<ResponseDTO> cadastrar(@RequestBody @Valid RegistrationDTO dados, UriComponentsBuilder uriBuilder){
        var livro = new Book(dados);
        repository.save(livro);

        var uri = uriBuilder.path("/livro/{id}").buildAndExpand(livro.getId()).toUri();
        return ResponseEntity.created(uri).body(new ResponseDTO(livro));
    }

    // Prioriza a lista de acordo com a disponibilidade dele e é ordenada pelo título.
    @GetMapping
    public ResponseEntity<Page<ListingDTO>> listar(@PageableDefault(page = 0, size = 10, sort = {"disponivel", "titulo"})Pageable paginacao){
        var pagina = repository.findAllByAtivoTrue(paginacao).map(ListingDTO::new);
        return ResponseEntity.ok(pagina);
    }

    // Atualiza alguma valor no BD
    @PutMapping
    @Transactional
    public ResponseEntity<ResponseDTO> atualizar(@RequestBody @Valid UpdateDTO dados){
        var livro = repository.getReferenceById(dados.id());
        livro.atualizar(dados);
        return ResponseEntity.ok(new ResponseDTO(livro));
    }

    //exclui o livro com id informado
    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity excluir(@PathVariable Long id){
        var livro = repository.getReferenceById(id);
        livro.excluir();
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/rent/id/{id}")
    @Transactional
    public ResponseEntity rentById(@PathVariable Long id){
        rentService.rentById(id);
        return ResponseEntity.ok("Livro alugado com sucesso!");
    }

    @PutMapping("/rent/titulo/{titulo}")
    @Transactional
    public ResponseEntity rentByTitulo(@PathVariable String titulo){
        rentService.rentByTitulo(titulo);
        return ResponseEntity.ok("Livro alugado com sucesso!");
    }

}

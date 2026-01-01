package com.biblioteca.biblioteca_api.service.book;

import com.biblioteca.biblioteca_api.domain.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RentService {

    @Autowired
    private BookRepository repository;

    public void rentById(Long id) {
        var byId = repository.rentById(id);
        if(repository.findById(id) == null) throw new RuntimeException("Livro não encontrado");
        if (byId == 0) throw new RuntimeException("Livro já está alugado");
    }

    public void rentByTitulo(String titulo) {
        var byTitulo = repository.rentkByTitulo(titulo);
        if(repository.findByTitulo(titulo) == null) throw new RuntimeException("Livro não encontrado");
        if (byTitulo == 0) throw new RuntimeException("Livro já está alugado");

    }

}

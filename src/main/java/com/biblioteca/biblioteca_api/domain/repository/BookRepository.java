package com.biblioteca.biblioteca_api.domain.repository;

import com.biblioteca.biblioteca_api.domain.book.Book;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book,Long> {

    Page<Book> findAllByAtivoTrue(Pageable pageable);

    Optional<Book> findByTitulo(String titulo);
    String getReferenceByTitulo(String titulo);

    @Modifying
    @Transactional
    @Query("UPDATE Book l SET l.disponivel = false WHERE l.id = :id AND l.disponivel = true")
    int rentById(Long id);

    @Modifying
    @Transactional
    @Query("UPDATE Book l SET l.disponivel = false WHERE l.titulo = :titulo AND l.disponivel = true")
    int rentkByTitulo(String titulo);


}

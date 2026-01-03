package com.biblioteca.biblioteca_api.Controller;

import com.biblioteca.biblioteca_api.domain.repository.AuthenticationRepository;
import com.biblioteca.biblioteca_api.domain.user.UserRole;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AuthenticationRepository repository;

    @PutMapping("/promote/{id}")
    @Transactional
    public ResponseEntity promoteAdmin(@PathVariable Long id){
        var user = repository.getReferenceById(id);
        user.setRole(UserRole.ADMIN);
        return ResponseEntity.ok("Usuario promovido a ADMIN com sucesso!");
    }

}

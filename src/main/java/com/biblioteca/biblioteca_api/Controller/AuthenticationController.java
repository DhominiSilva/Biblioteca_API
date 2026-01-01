package com.biblioteca.biblioteca_api.Controller;

import com.biblioteca.biblioteca_api.domain.repository.AuthenticationRepository;
import com.biblioteca.biblioteca_api.domain.user.AuthenticationDTO;
import com.biblioteca.biblioteca_api.domain.user.LoginResponseDTO;
import com.biblioteca.biblioteca_api.domain.user.RegisterDTO;
import com.biblioteca.biblioteca_api.domain.user.User;
import com.biblioteca.biblioteca_api.infra.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private AuthenticationRepository repository;

    @Autowired
    private TokenService tokenService;

    @PostMapping("/login")
    public ResponseEntity login(@RequestBody @Valid AuthenticationDTO data){
        var checkLogin = new UsernamePasswordAuthenticationToken(data.login(), data.password());
        var authentication = authenticationManager.authenticate(checkLogin);

        var token = tokenService.generatorToken((User) authentication.getPrincipal());

        return ResponseEntity.ok(new LoginResponseDTO(token));
    }

    @PostMapping("/register")
    public ResponseEntity register(@RequestBody @Valid RegisterDTO data){
        if(repository.findByLogin(data.login()) != null) return ResponseEntity.badRequest().build();

        var encryptedPassword = new BCryptPasswordEncoder().encode(data.password());
        var user = new User(data.login(), encryptedPassword, data.role());
        repository.save(user);

        return ResponseEntity.ok().build();
    }

}

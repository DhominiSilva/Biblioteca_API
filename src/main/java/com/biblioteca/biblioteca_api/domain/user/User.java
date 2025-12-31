package com.biblioteca.biblioteca_api.domain.user;

import jakarta.persistence.*;
import lombok.*;

@Table(name = "usuario")
@Entity(name = "user")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class User {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String login;

    private String password;

    @Enumerated(EnumType.STRING) // obriga a salvar o role como uma string no BD ao inves de 0-1
    private UserRole role;

    public User(String login, String password, UserRole role) {
        this.login = login;
        this.password = password;
        this.role = role;
    }
}

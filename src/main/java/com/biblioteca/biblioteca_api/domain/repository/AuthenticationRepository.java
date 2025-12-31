package com.biblioteca.biblioteca_api.domain.repository;

import com.biblioteca.biblioteca_api.domain.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthenticationRepository extends JpaRepository<User, Long> {

    UserDetails findByLogin(String login);

}

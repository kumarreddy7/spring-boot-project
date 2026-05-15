package com.infinitevoidinteractive.authapp.auth.repository;

import com.infinitevoidinteractive.authapp.auth.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    // SELECT * FROM users WHERE email = ?
}
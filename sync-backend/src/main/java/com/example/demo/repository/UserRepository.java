package com.example.demo.repository;

import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // Spring sees the word "findBy" and automatically generates the SQL to search the 'username' column
    Optional<User> findByUsername(String username);
    
    Optional<User> findByEmail(String email);
    
    // Useful for checking if an account exists before registering a new one
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}

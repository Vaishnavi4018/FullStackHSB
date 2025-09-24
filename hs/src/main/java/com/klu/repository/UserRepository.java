package com.klu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);  // For duplicate email check
}

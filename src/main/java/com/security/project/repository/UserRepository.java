package com.security.project.repository;

import com.security.project.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Integer> {
    User findByUsername(String username);
    void deleteByUsername(String username);
    String findByRole(String role);
}

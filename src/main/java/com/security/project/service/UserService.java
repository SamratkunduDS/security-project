package com.security.project.service;

import com.security.project.model.User;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {
    User addUser(User user);
    User getUserByName(String name);
    List<User> getAllUsers();

    @Transactional
    void deleteByName(String name);
}


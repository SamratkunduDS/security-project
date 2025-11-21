package com.security.project.service.Impl;

import com.security.project.Exception.RoleNotFoundException;
import com.security.project.Exception.UserNotFoundException;
import com.security.project.model.User;
import com.security.project.repository.UserRepository;
import com.security.project.service.UserService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PostFilter;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Override
    public User addUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);

    }

    public String login(User user){
        User username = userRepository.findByUsername(user.getUsername());
        if(username!=null && passwordEncoder.matches(user.getPassword(),username.getPassword())){
            return "Login Successful";
        }
        return "Invalid username or password";
    }

    @Override
    public User getUserByName(String name) {
        return userRepository.findByUsername(name);
    }

    @Override
    @PostFilter("filterObject.role == authentication.name")
    public List<User> getAllUsers() {
        String role = getRole();
        if (role.equals("ADMIN") || role.equals("MANAGER")) {
            return userRepository.findAll();
        }
        else {
            throw new RoleNotFoundException("ONLY MANAGER AND ADMIN CAN ACCESS ALL USERS");
        }
    }
    public String getRole(){
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if(authentication==null){
                throw new RoleNotFoundException("Role not found");
            }
            return authentication.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .findFirst()
                    .orElseThrow(() -> new RoleNotFoundException("Role not found"));
    }

    @Transactional
    @Override
    public void deleteByName(String name) {

        if(userRepository.findByUsername(name) == null) {
            throw new UserNotFoundException("User not found");
        }
        User details = userRepository.findByUsername(name);
        if(details.getRole().toString().equals("ADMIN")) {
            throw new UserNotFoundException("Cannot delete admin user");
        }
        userRepository.deleteByUsername(name);

    }
}

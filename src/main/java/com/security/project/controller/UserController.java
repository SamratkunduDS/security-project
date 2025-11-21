package com.security.project.controller;

import com.security.project.model.User;
import com.security.project.service.Impl.UserServiceImpl;
import com.security.project.service.Impl.UserServiceSecurity;
import com.security.project.service.UserService;
import com.security.project.util.JWTUtil;
import jakarta.annotation.security.PermitAll;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.ResponseEntity.ok;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserServiceImpl userService;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JWTUtil jwtUtil;
    @PostMapping("/login")
    public String home(@RequestBody User user) {
        try{
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword())
            );
//            jwtUtil.generateToken(user.getUsername());
            return jwtUtil.generateToken(user.getUsername());
        }
        catch (Exception e){
            throw e;
        }
    }

    @PostMapping("/register")
    public String register(@RequestBody User user) {
        userService.addUser(user);
        return jwtUtil.generateToken(user.getUsername());
    }

    @PostMapping("/add")
    @PreAuthorize("hasAuthority('WRITE')")
    public User addUser(@RequestBody User user) {
        userService.addUser(user);
        return user;
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('READ_ONLY')")
    public User getUserByName(@PathVariable("id") String name) {
        return userService.getUserByName(name);
    }
//   BasicAuthenticationFilter

    @GetMapping("/all")
    @PreAuthorize("hasAuthority('READ_ONLY')")
    public ResponseEntity<List<User>> getAllUsers() {
        return new ResponseEntity<List<User>>(userService.getAllUsers(),HttpStatus.ACCEPTED);
    }
    @DeleteMapping("/delete/{name}")
    @PreAuthorize("hasAuthority('DELETE')")
    public void deleteUserByName(@PathVariable("name") String name){
        userService.deleteByName(name);
    }
}

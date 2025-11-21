package com.security.project.Exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<UserNotFoundException> handleUserNotFoundException(UserNotFoundException ex){
        return ResponseEntity.status(404).body(ex);
    }
    @ExceptionHandler(RoleNotFoundException.class)
    public ResponseEntity<RoleNotFoundException> handleRoleNotFoundException(RoleNotFoundException ex){
        return ResponseEntity.status(404).body(ex);
    }
}

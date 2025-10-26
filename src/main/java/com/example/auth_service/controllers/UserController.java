package com.example.auth_service.controllers;

import com.example.auth_service.dtos.Error;
import com.example.auth_service.dtos.UserResponseDTO;
import com.example.auth_service.models.User;
import com.example.auth_service.services.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/users")
@AllArgsConstructor()
public class UserController {

    UserService userService;

    @GetMapping("{username}")
    public ResponseEntity<Object> getUser(@PathVariable String username) {
        try {
            User user = userService.findUserByUsername(username);
            return ResponseEntity.ok(new UserResponseDTO(user));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new Error(e.getMessage()));
        }
    }

}

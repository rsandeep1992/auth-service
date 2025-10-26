package com.example.auth_service.controllers;

import com.example.auth_service.dtos.LoginRequestDTO;
import com.example.auth_service.dtos.UserRequestDTO;
import com.example.auth_service.models.User;
import com.example.auth_service.repositories.UserRepository;
import com.example.auth_service.security.JwtUtil;
import com.example.auth_service.services.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody UserRequestDTO userRequestDTO) {
        try {
            User user = userRequestDTO.toUser();
            authService.updatePassword(user, userRequestDTO.getPassword());
            authService.createUser(user);
            userRepository.save(user);
            return ResponseEntity.ok("Account created successfully...");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequestDTO loginRequestDTO) {
        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequestDTO.getUsername(), loginRequestDTO.getPassword())
            );
            if (auth.isAuthenticated()) {
                return ResponseEntity.ok(jwtUtil.generateToken(loginRequestDTO.getUsername()));
            } else {
                throw new RuntimeException("Invalid login credentials...");
            }
        } catch (BadCredentialsException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

}

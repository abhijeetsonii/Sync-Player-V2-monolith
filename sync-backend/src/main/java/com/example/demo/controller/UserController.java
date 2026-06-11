package com.example.demo.controller;

import com.example.demo.dto.UserDto;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*") // Allows your React app to make requests here
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody Map<String, String> payload) {
        try {
            String username = payload.get("username");
            String email = payload.get("email");
            String password = payload.get("password"); // ADD THIS
            // Validate basic inputs
            if (username == null || email == null || password == null) {
                return ResponseEntity.badRequest().body("Username, email, and password are required.");
            }

            UserDto newUser = userService.registerUser(username, email, password);
            return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
            
        } catch (RuntimeException e) {
            // Catches the "Username or Email already exists" error from our Service
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }
}
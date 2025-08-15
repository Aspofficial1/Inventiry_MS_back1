package com.headphone_stock_management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.Optional;
import com.headphone_stock_management.entity.User;
import com.headphone_stock_management.repository.UserRepository;


import java.util.Optional;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // LOGIN - under /api/auth/login
    @PostMapping("/api/auth/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> userMap) {
        String username = userMap.get("username");
        String password = userMap.get("password");

        Optional<User> user = userRepository.findByUsername(username);
        if (user.isPresent() && user.get().getPassword().equals(password)) {
            User loggedInUser = user.get();
            loggedInUser.setPassword(null);
            return ResponseEntity.ok(loggedInUser);
        } else {
            return ResponseEntity.status(401).body("Invalid username or password");
        }
    }

    // CREATE user
    @PostMapping("/api/users")
    public ResponseEntity<?> addUser(@RequestBody User user) {
        if(userRepository.findByUsername(user.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username already exists");
        }
        User savedUser = userRepository.save(user);
        savedUser.setPassword(null);
        return ResponseEntity.ok(savedUser);
    }

    // READ user by id
    @GetMapping("/api/users/{id}")
    public ResponseEntity<?> getUserById(@PathVariable int id) {
        Optional<User> user = userRepository.findById(id);
        if(user.isPresent()) {
            User foundUser = user.get();
            foundUser.setPassword(null);
            return ResponseEntity.ok(foundUser);
        } else {
            return ResponseEntity.status(404).body("User not found");
        }
    }

    // UPDATE user password by id
    @PutMapping("/api/users/{id}")
    public ResponseEntity<?> updateUserPassword(@PathVariable int id, @RequestBody Map<String, String> updateMap) {
        Optional<User> userOpt = userRepository.findById(id);
        if(userOpt.isPresent()) {
            User user = userOpt.get();
            String newPassword = updateMap.get("password");
            if(newPassword == null || newPassword.trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Password is required");
            }
            user.setPassword(newPassword);
            userRepository.save(user);
            user.setPassword(null);
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.status(404).body("User not found");
        }
    }

    // DELETE user by id
    @DeleteMapping("/api/users/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable int id) {
        if(userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return ResponseEntity.ok("User deleted successfully");
        } else {
            return ResponseEntity.status(404).body("User not found");
        }
    }
}

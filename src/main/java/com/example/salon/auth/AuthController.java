package com.example.salon.auth;

import com.example.salon.user.Role;
import com.example.salon.user.User;
import com.example.salon.user.UserService;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupRequest request) {
        try {
            User user = userService.createUser(
                    request.getUsername(),
                    request.getEmail(),
                    request.getPassword(),
                    Role.ROLE_USER
            );
            return ResponseEntity.ok("User created successfully: " + user.getUsername());
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            // DEBUG: Print login attempt
            System.out.println("=== LOGIN ATTEMPT ===");
            System.out.println("Username: " + request.getUsername());
            System.out.println("Password: " + request.getPassword());

            // Check if user exists first
            var userOpt = userService.findByUsername(request.getUsername());
            if (userOpt.isEmpty()) {
                System.out.println("ERROR: User not found in database");
                return ResponseEntity.badRequest().body("User not found");
            }

            User dbUser = userOpt.get();
            System.out.println("Found user in DB: " + dbUser.getUsername());
            System.out.println("Stored password in DB: " + dbUser.getPassword());

            // Try authentication
            User user = userService.authenticateUser(request.getUsername(), request.getPassword());
            System.out.println("Authentication successful!");

            return ResponseEntity.ok("Login successful - " + user.getUsername() + " (" + user.getRole() + ")");
        } catch (Exception e) {
            System.out.println("LOGIN FAILED: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Invalid credentials: " + e.getMessage());
        }
    }

    public static class SignupRequest {
        @NotBlank
        private String username;

        @Email
        @NotBlank
        private String email;

        @NotBlank
        private String password;

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }

    public static class LoginRequest {
        @NotBlank
        private String username;

        @NotBlank
        private String password;

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }

        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}

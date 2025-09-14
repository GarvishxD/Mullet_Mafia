package com.example.salon.user;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Get current user profile (simplified - no security for now)
    @GetMapping("/profile/{username}")
    public ResponseEntity<UserProfileResponse> getUserProfile(@PathVariable String username) {
        try {
            Optional<User> user = userService.findByUsername(username);
            if (user.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            UserProfileResponse userProfile = new UserProfileResponse(
                    user.get().getId(),
                    user.get().getUsername(),
                    user.get().getEmail(),
                    user.get().getRole().name()
            );

            return ResponseEntity.ok(userProfile);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    // Get user by ID
    @GetMapping("/{id}")
    public ResponseEntity<UserProfileResponse> getUserById(@PathVariable Long id) {
        try {
            Optional<User> user = userService.findById(id);
            if (user.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            UserProfileResponse userProfile = new UserProfileResponse(
                    user.get().getId(),
                    user.get().getUsername(),
                    user.get().getEmail(),
                    user.get().getRole().name()
            );

            return ResponseEntity.ok(userProfile);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    // Get all users
    @GetMapping
    public ResponseEntity<List<UserProfileResponse>> getAllUsers() {
        try {
            List<User> users = userService.getAllUsers();
            List<UserProfileResponse> userProfiles = users.stream()
                    .map(user -> new UserProfileResponse(
                            user.getId(),
                            user.getUsername(),
                            user.getEmail(),
                            user.getRole().name()
                    ))
                    .toList();

            return ResponseEntity.ok(userProfiles);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    // Delete user account
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            return ResponseEntity.ok("User deleted successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Internal server error");
        }
    }

    // FIXED: Simplified user statistics - matches UserService return type
    @GetMapping("/stats")
    public ResponseEntity<String> getUserStats() {
        try {
            String stats = userService.getUserStatistics(); // UserService returns String
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    // Search users
    @GetMapping("/search")
    public ResponseEntity<List<UserProfileResponse>> searchUsers(
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String email) {
        try {
            List<User> users;

            if (username != null && !username.trim().isEmpty()) {
                users = userService.findByUsernameContaining(username.trim());
            } else if (email != null && !email.trim().isEmpty()) {
                users = userService.findByEmailContaining(email.trim());
            } else {
                return ResponseEntity.badRequest().build();
            }

            List<UserProfileResponse> userProfiles = users.stream()
                    .map(user -> new UserProfileResponse(
                            user.getId(),
                            user.getUsername(),
                            user.getEmail(),
                            user.getRole().name()
                    ))
                    .toList();

            return ResponseEntity.ok(userProfiles);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    // DTOs and Records - Keep these in UserController
    public record UserProfileResponse(
            Long id,
            String username,
            String email,
            String role
    ) {}

    // REMOVED: UserStatsResponse record - not needed since UserService returns String
}

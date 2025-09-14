package com.example.salon.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Create new user
    public User createUser(String username, String email, String password, Role role) {
        if (userRepository.existsByUsername(username)) {
            throw new RuntimeException("Username already exists");
        }
        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(role);

        return userRepository.save(user);
    }

    // FIXED: Authenticate user (handles both plain text and encrypted passwords)
    public User authenticateUser(String username, String password) {
        System.out.println("=== AUTHENTICATION DEBUG ===");
        System.out.println("Looking for username: " + username);

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        System.out.println("Found user: " + user.getUsername());
        System.out.println("Stored password: '" + user.getPassword() + "'");
        System.out.println("Input password: '" + password + "'");

        // Check if password is plain text (exact match)
        if (user.getPassword().equals(password)) {
            System.out.println("✅ Plain text password match!");
            return user;
        }

        // Check if password is encrypted
        boolean encrypted = passwordEncoder.matches(password, user.getPassword());
        System.out.println("Encrypted password match: " + encrypted);
        if (encrypted) {
            System.out.println("✅ Encrypted password match!");
            return user;
        }

        System.out.println("❌ No password match found");
        throw new RuntimeException("Invalid password");
    }

    // Find user by username
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    // Find user by ID
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    // Get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Delete user
    public void deleteUser(Long userId) {
        if (userId == null) {
            throw new RuntimeException("User ID cannot be null");
        }

        if (!userRepository.existsById(userId)) {
            throw new RuntimeException("User not found with id: " + userId);
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getRole() != null && user.getRole().name().equals("ROLE_ADMIN")) {
            throw new RuntimeException("Cannot delete admin users");
        }

        userRepository.deleteById(userId);
    }

    // Search users
    public List<User> findByUsernameContaining(String username) {
        return userRepository.findAll().stream()
                .filter(user -> user.getUsername().toLowerCase().contains(username.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<User> findByEmailContaining(String email) {
        return userRepository.findAll().stream()
                .filter(user -> user.getEmail().toLowerCase().contains(email.toLowerCase()))
                .collect(Collectors.toList());
    }

    // Simplified user statistics method (no complex response class)
    public String getUserStatistics() {
        List<User> allUsers = userRepository.findAll();

        long totalUsers = allUsers.size();
        long totalAdmins = allUsers.stream()
                .filter(user -> user.getRole() == Role.ROLE_ADMIN)
                .count();
        long totalRegularUsers = totalUsers - totalAdmins;

        return "Total Users: " + totalUsers +
                ", Admins: " + totalAdmins +
                ", Regular Users: " + totalRegularUsers;
    }
}

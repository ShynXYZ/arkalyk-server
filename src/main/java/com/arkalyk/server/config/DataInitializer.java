package com.arkalyk.server.config;

import com.arkalyk.server.model.User;
import com.arkalyk.server.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        createUserIfNotExists("admin", "admin@arkalyk.kz", "admin123", User.Role.ADMIN);
        createUserIfNotExists("tourist", "tourist@example.com", "user123", User.Role.USER);
    }

    private void createUserIfNotExists(String username, String email, String password, User.Role role) {
        if (userRepository.existsByUsername(username)) {
            return;
        }
        User user = User.builder()
                .username(username)
                .email(email)
                .password(passwordEncoder.encode(password))
                .role(role)
                .build();
        userRepository.save(user);
        log.info("Created user: {} / {} (role: {})", username, password, role);
    }
}

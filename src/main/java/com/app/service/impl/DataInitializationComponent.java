package com.app.service.impl;

import com.app.domain.UserRole;
import com.app.entity.User;
import com.app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializationComponent implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String @NonNull ... args) {
        initializeAdminUser();
    }

    private void initializeAdminUser() {
        String adminEmail = "admin@gmail.com";
        String adminPassword = "admin";

        if (userRepository.findByEmail(adminEmail) == null) {
            User user = User.builder()
                    .password(passwordEncoder.encode(adminPassword))
                    .email(adminEmail)
                    .fullName("Library Management System")
                    .role(UserRole.ROLE_ADMIN)
                    .build();

            userRepository.save(user);
        }
    }
}

package com.flowchat.auth_service.config;

import com.flowchat.auth_service.entities.User;
import com.flowchat.common.enums.Role;
import com.flowchat.auth_service.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${ADMIN_EMAIL}")
    private String adminEmail;

    @Value("${ADMIN_PASSWORD}")
    private String adminPassword;

    @Value("${ADMIN_FIRSTNAME}")
    private String adminFirstName;

    @Value("${ADMIN_LASTNAME}")
    private String adminLastName;

    @Override
    public void run(String... args) {
        initializeAdmin();
    }

    private void initializeAdmin() {
        if (userRepository.findByEmail(adminEmail).isEmpty()) {
            User admin = User.builder()
                    .email(adminEmail)
                    .password(passwordEncoder.encode(adminPassword))
                    .firstName(adminFirstName)
                    .lastName(adminLastName)
                    .role(Role.ADMIN)
                    .isApproved(true)
                    .enabled(true)
                    .build();

            userRepository.save(admin);
            log.info("Compte administrateur par défaut créé : {}", adminEmail);
        } else {
            log.info("Le compte administrateur par défaut existe déjà.");
        }
    }
}

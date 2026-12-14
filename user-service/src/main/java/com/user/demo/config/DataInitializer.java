package com.user.demo.config;

import java.time.LocalDateTime;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.user.demo.entity.Role;
import com.user.demo.entity.User;
import com.user.demo.repository.UserRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    final UserRepository userRepository;
    final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (!userRepository.existsByEmail("admin@schoolstore.com")) {
            User admin = new User();

            admin.setFullName("Admin");
            admin.setEmail("admin@schoolstore.com");
            admin.setPassword(passwordEncoder.encode("admin12345"));
            admin.setRole(Role.ADMIN);
            admin.setActive(true);
            admin.setCreatedAt(LocalDateTime.now());

            userRepository.save(admin);
        }
    }
}

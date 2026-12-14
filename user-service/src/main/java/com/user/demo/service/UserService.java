package com.user.demo.service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.user.demo.dto.ErrorResponseDto;
import com.user.demo.dto.LoginRequestDto;
import com.user.demo.dto.LoginResponseDto;
import com.user.demo.dto.RegisterRequestDto;
import com.user.demo.dto.UpdateUserRequestDto;
import com.user.demo.dto.UserResponseDto;
import com.user.demo.entity.Role;
import com.user.demo.entity.User;
import com.user.demo.repository.UserRepository;

@Service
public class UserService {
    final UserRepository userRepository;
    final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    private ErrorResponseDto createError(int status, String message, String field, String error) {
        return new ErrorResponseDto(status, message, Map.of(field, error));
    }

    public Object register(RegisterRequestDto dto) {

        try {
            if (userRepository.existsByEmail(dto.getEmail())) {
                return createError(409, "Email is already registered", "email", "Another user has this email");
            }

            User user = new User();

            user.setFullName(dto.getFullName());
            user.setEmail(dto.getEmail());
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
            user.setPhone(dto.getPhone());
            user.setRole(Role.CUSTOMER);
            user.setActive(true);
            user.setCreatedAt(LocalDateTime.now());

            User savedUser = userRepository.save(user);

            return new UserResponseDto(savedUser.getId(), savedUser.getFullName(), savedUser.getEmail(), savedUser.getPhone(), savedUser.getRole(), savedUser.isActive(), savedUser.getCreatedAt());

        } catch (DataIntegrityViolationException e) {
            return createError(409, "User conflict", "user", "User violates a database constraint");

        } catch (Exception e) {
            return createError(500, "Failed to register user", "server", "Internal server error");
        }
    }

    public Object login(LoginRequestDto dto) {

        try {
            User user = userRepository.findByEmail(dto.getEmail())
                .orElse(null);

            if (user == null || !passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
                return createError(401, "Wrong email or password", "login", "Email or password is not correct");
            }

            if (!user.isActive()) {
                return createError(401, "Account is deactivated", "active", "This account was deactivated by an admin");
            }

            return new LoginResponseDto(user.getId(), user.getRole());

        } catch (Exception e) {
            return createError(500, "Failed to login", "server", "Internal server error");
        }
    }

    public Object getUser(UUID id) {
        try {
            User user = userRepository.findById(id)
                .orElse(null);

            if (user == null) {
                return createError(404, "User not found", "id", "User does not exist");
            }

            return new UserResponseDto(user.getId(), user.getFullName(), user.getEmail(), user.getPhone(), user.getRole(), user.isActive(), user.getCreatedAt());

        } catch (Exception e) {
            return createError(500, "Failed to retrieve user", "server", "Internal server error");
        }
    }

    public Object getAllUsers() {

        try {
            return userRepository.findAll()
                .stream()
                .map(user -> new UserResponseDto(user.getId(), user.getFullName(), user.getEmail(), user.getPhone(), user.getRole(), user.isActive(), user.getCreatedAt()))
                .toList();

        } catch (Exception e) {
            return createError(500, "Failed to retrieve users", "server", "Internal server error");
        }
    }

    public Object updateUser(UUID id, UpdateUserRequestDto dto) {
        try {
            User user = userRepository.findById(id)
                .orElse(null);

            if (user == null) {
                return createError(404, "User not found", "id", "User does not exist");
            }

            user.setFullName(dto.getFullName());
            user.setPhone(dto.getPhone());

            User savedUser = userRepository.save(user);

            return new UserResponseDto(savedUser.getId(), savedUser.getFullName(), savedUser.getEmail(), savedUser.getPhone(), savedUser.getRole(), savedUser.isActive(), savedUser.getCreatedAt());

        } catch (Exception e) {
            return createError(500, "Failed to update user", "server", "Internal server error");
        }
    }

    public Object changeStatus(UUID id, boolean active, UUID adminId) {
        try {
            if (id.equals(adminId) && !active) {
                return createError(409, "You cannot deactivate your own account", "id", "This is your own account");
            }

            User user = userRepository.findById(id)
                .orElse(null);

            if (user == null) {
                return createError(404, "User not found", "id", "User does not exist");
            }

            user.setActive(active);

            User savedUser = userRepository.save(user);

            return new UserResponseDto(savedUser.getId(), savedUser.getFullName(), savedUser.getEmail(), savedUser.getPhone(), savedUser.getRole(), savedUser.isActive(), savedUser.getCreatedAt());

        } catch (Exception e) {
            return createError(500, "Failed to change user status", "server", "Internal server error");
        }
    }
}

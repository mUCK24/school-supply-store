package com.user.demo.controller;

import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user.demo.dto.ErrorResponseDto;
import com.user.demo.dto.StatusRequestDto;
import com.user.demo.dto.UpdateUserRequestDto;
import com.user.demo.service.UserService;

import jakarta.validation.Valid;

@RequestMapping("/api/v1/users")
@RestController
public class UserController {

    final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    public Object getMe(
            @RequestHeader(value = "X-User-Id", required = false) UUID userId) {

        if (userId == null) {
            return new ErrorResponseDto(401, "Please login first", null);
        }
        return userService.getUser(userId);
    }

    @PostMapping("/update-me")
    public Object updateMe(
            @Valid @RequestBody UpdateUserRequestDto dto,
            @RequestHeader(value = "X-User-Id", required = false) UUID userId) {

        if (userId == null) {
            return new ErrorResponseDto(401, "Please login first", null);
        }
        return userService.updateUser(userId, dto);
    }

    @GetMapping("/all-users")
    public Object getAllUsers(
            @RequestHeader(value = "X-User-Role", required = false) String role) {

        if (!"ADMIN".equals(role)) {
            return new ErrorResponseDto(403, "Only admin can see all users", null);
        }
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public Object getUser(@PathVariable UUID id,
            @RequestHeader(value = "X-User-Role", required = false) String role) {

        if (!"ADMIN".equals(role)) {
            return new ErrorResponseDto(403, "Only admin can see other users", null);
        }
        return userService.getUser(id);
    }

    @PostMapping("/change-status/{id}")
    public Object changeStatus(@PathVariable UUID id,
            @Valid @RequestBody StatusRequestDto dto,
            @RequestHeader(value = "X-User-Id", required = false) UUID userId,
            @RequestHeader(value = "X-User-Role", required = false) String role) {

        if (userId == null) {
            return new ErrorResponseDto(401, "Please login first", null);
        }
        if (!"ADMIN".equals(role)) {
            return new ErrorResponseDto(403, "Only admin can change a user's status", null);
        }
        return userService.changeStatus(id, dto.getActive(), userId);
    }
}

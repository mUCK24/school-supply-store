package com.user.demo.dto;

import java.util.UUID;

import com.user.demo.entity.Role;

public class LoginResponseDto {

    private UUID userId;
    private Role role;

    public LoginResponseDto() {

    }

    public LoginResponseDto(UUID userId, Role role) {
        this.userId = userId;
        this.role = role;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}

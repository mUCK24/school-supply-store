package com.user.demo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user.demo.dto.LoginRequestDto;
import com.user.demo.dto.RegisterRequestDto;
import com.user.demo.service.UserService;

import jakarta.validation.Valid;

@RequestMapping("/api/v1/auth")
@RestController
public class AuthController {

    final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public Object register(@Valid @RequestBody RegisterRequestDto dto) {
        return userService.register(dto);
    }

    @PostMapping("/login")
    public Object login(@Valid @RequestBody LoginRequestDto dto) {
        return userService.login(dto);
    }
}

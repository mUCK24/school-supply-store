package com.user.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class LoginRequestDto {
    public static final String ERROR_MESSAGE_EMAIL_EXISTING = "Email is required";
    public static final String ERROR_MESSAGE_EMAIL_VALID = "Email is not valid";
    public static final String ERROR_MESSAGE_PASSWORD_EXISTING = "Password is required";

    @NotBlank(message = ERROR_MESSAGE_EMAIL_EXISTING)
    @Email(message = ERROR_MESSAGE_EMAIL_VALID)
    private String email;

    @NotBlank(message = ERROR_MESSAGE_PASSWORD_EXISTING)
    private String password;

    public LoginRequestDto() {

    }

    public LoginRequestDto(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

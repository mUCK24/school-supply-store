package com.user.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RegisterRequestDto {
    public static final String ERROR_MESSAGE_NAME_EXISTING = "Full name is required";
    public static final String ERROR_MESSAGE_NAME_LENGTH = "Full name must be between 3 and 50 characters";
    public static final String ERROR_MESSAGE_EMAIL_EXISTING = "Email is required";
    public static final String ERROR_MESSAGE_EMAIL_VALID = "Email is not valid";
    public static final String ERROR_MESSAGE_PASSWORD_EXISTING = "Password is required";
    public static final String ERROR_MESSAGE_PASSWORD_LENGTH = "Password must be at least 8 characters";
    public static final String ERROR_MESSAGE_PHONE_VALID = "Phone must be 11 digits and start with 010, 011, 012 or 015";

    @NotBlank(message = ERROR_MESSAGE_NAME_EXISTING)
    @Size(min = 3, max = 50, message = ERROR_MESSAGE_NAME_LENGTH)
    private String fullName;

    @NotBlank(message = ERROR_MESSAGE_EMAIL_EXISTING)
    @Email(message = ERROR_MESSAGE_EMAIL_VALID)
    private String email;

    @NotBlank(message = ERROR_MESSAGE_PASSWORD_EXISTING)
    @Size(min = 8, message = ERROR_MESSAGE_PASSWORD_LENGTH)
    private String password;

    @Pattern(regexp = "01[0125]\\d{8}", message = ERROR_MESSAGE_PHONE_VALID)
    private String phone;

    public RegisterRequestDto() {

    }

    public RegisterRequestDto(String fullName, String email, String password, String phone) {
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.phone = phone;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}

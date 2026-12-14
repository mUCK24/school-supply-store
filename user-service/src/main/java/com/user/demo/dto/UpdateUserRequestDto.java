package com.user.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UpdateUserRequestDto {
    public static final String ERROR_MESSAGE_NAME_EXISTING = "Full name is required";
    public static final String ERROR_MESSAGE_NAME_LENGTH = "Full name must be between 3 and 50 characters";
    public static final String ERROR_MESSAGE_PHONE_VALID = "Phone must be 11 digits and start with 010, 011, 012 or 015";

    @NotBlank(message = ERROR_MESSAGE_NAME_EXISTING)
    @Size(min = 3, max = 50, message = ERROR_MESSAGE_NAME_LENGTH)
    private String fullName;

    @Pattern(regexp = "01[0125]\\d{8}", message = ERROR_MESSAGE_PHONE_VALID)
    private String phone;

    public UpdateUserRequestDto() {

    }

    public UpdateUserRequestDto(String fullName, String phone) {
        this.fullName = fullName;
        this.phone = phone;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}

package com.user.demo.dto;

import jakarta.validation.constraints.NotNull;

public class StatusRequestDto {
    public static final String ERROR_MESSAGE_ACTIVE_EXISTING = "Active is required";

    @NotNull(message = ERROR_MESSAGE_ACTIVE_EXISTING)
    private Boolean active;

    public StatusRequestDto() {

    }

    public StatusRequestDto(Boolean active) {
        this.active = active;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}

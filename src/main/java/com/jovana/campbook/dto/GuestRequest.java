package com.jovana.campbook.dto;

import com.jovana.campbook.entity.Guest;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record GuestRequest(
        @NotBlank(message = "First name is required")
        String firstName,
        @NotBlank(message = "Last name is required")
        String lastName,
        @NotBlank(message = "Email is required")
        @Email(message = "Email must be valid")
        String email,
        @NotBlank(message = "Country is required")
        String country,
        String phone
) {
    public Guest toEntity() {
        return new Guest(firstName, lastName, email, phone, country);
    }
}

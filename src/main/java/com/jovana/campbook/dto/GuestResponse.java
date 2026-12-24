package com.jovana.campbook.dto;

import com.jovana.campbook.entity.Guest;

public record GuestResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phone,
        String country
) {
    public static GuestResponse from(Guest guest) {
        return new GuestResponse(
                guest.getId(),
                guest.getFirstName(),
                guest.getLastName(),
                guest.getEmail(),
                guest.getPhone(),
                guest.getCountry()
        );
    }
}

package com.jovana.campbook.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record ReservationRequest(
        @NotNull(message = "Guest is required")
        Long guestId,
        @NotNull(message = "Campsite is required")
        Long campsiteId,

        @NotNull(message = "Check-in date is required")
        @FutureOrPresent(message = "Check-in date cannot be in the past")
        LocalDate checkInDate,
        @NotNull(message = "Check-out date is required")
        LocalDate checkOutDate,

        @NotNull(message = "number of guests is required")
        @Min(value=1,message="Number of guests must be at least 1")
        Integer numberOfGuests


) {
}

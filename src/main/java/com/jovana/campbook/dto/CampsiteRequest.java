package com.jovana.campbook.dto;

import com.jovana.campbook.entity.Campsite;
import com.jovana.campbook.entity.CampsiteType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record CampsiteRequest(
        @NotBlank(message = "Name is required")
        String name,
        @NotNull(message = "Type is required")
        CampsiteType type,
        @NotNull(message = "Price per night is required")
        @Positive(message = "Price per night must be positive")
        BigDecimal pricePerNight,
        @NotNull(message = "Capacity is required")
        @Min(value = 1, message = "Capacity must me at least 1")
        Integer capacity) {
    public Campsite toEntity() {
        return new Campsite(name, type, pricePerNight, capacity);
    }
}

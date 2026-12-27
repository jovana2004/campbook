package com.jovana.campbook.dto;

import com.jovana.campbook.entity.Role;

public record AuthResponse(
        String token,
        String email,
        Role role
) {
}

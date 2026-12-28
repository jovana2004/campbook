package com.jovana.campbook.dto;

import com.jovana.campbook.entity.Role;
import com.jovana.campbook.entity.User;

public record UserResponse(Long id, String email, Role role) {
    public static UserResponse from(User user){
        return new UserResponse(user.getId(), user.getEmail() ,user.getRole());
    }
}

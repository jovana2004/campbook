package com.jovana.campbook.controller;

import com.jovana.campbook.dto.CreateUserRequest;
import com.jovana.campbook.dto.UserResponse;
import com.jovana.campbook.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping
    public List<UserResponse> getAll(){
        return userService.findAll().stream().map(UserResponse::from).toList();
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse create(@Valid @RequestBody CreateUserRequest request){
        return UserResponse.from(userService.create(request));
    }
}

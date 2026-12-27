package com.jovana.campbook.service;

import com.jovana.campbook.dto.AuthResponse;
import com.jovana.campbook.dto.LoginRequest;
import com.jovana.campbook.dto.RegisterRequest;
import com.jovana.campbook.entity.Role;
import com.jovana.campbook.entity.User;
import com.jovana.campbook.exception.DuplicateResourceException;
import com.jovana.campbook.exception.InvalidCredentialsException;
import com.jovana.campbook.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, TokenService tokenService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
    }
    public AuthResponse register(RegisterRequest request){
        if(userRepository.existsByEmail(request.email())){
            throw new DuplicateResourceException("User with email"+request.email()+"already exists");

        }
        String hashedPassword=passwordEncoder.encode(request.password());
        User user=new User(request.email(),hashedPassword, Role.GUEST);
        userRepository.save(user);
        String token=tokenService.generateToken(user);
        return new AuthResponse(token,user.getEmail(),user.getRole());

    }
    public AuthResponse login(LoginRequest request){
        User user=userRepository.findByEmail(request.email()).orElseThrow(()-> new InvalidCredentialsException("Invalid email or password"));
        if(!passwordEncoder.matches(request.password(), user.getPassword())){
            throw new InvalidCredentialsException("Invalid email or password");
        }
        String token=tokenService.generateToken(user);
        return new AuthResponse(token,user.getEmail(),user.getRole());
    }
}

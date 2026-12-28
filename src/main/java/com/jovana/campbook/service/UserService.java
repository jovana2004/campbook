package com.jovana.campbook.service;

import com.jovana.campbook.dto.CreateUserRequest;
import com.jovana.campbook.entity.User;
import com.jovana.campbook.exception.DuplicateResourceException;
import com.jovana.campbook.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    public List<User> findAll(){
        return userRepository.findAll();
    }
    public User create(CreateUserRequest request){
        if(userRepository.existsByEmail(request.email())){
            throw new DuplicateResourceException("User with email "+request.email()+" already exists");
        }
        User user=new User(request.email(),passwordEncoder.encode(request.password()),request.role());
        return userRepository.save(user);

    }
}

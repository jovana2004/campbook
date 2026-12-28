package com.jovana.campbook.config;

import com.jovana.campbook.entity.Role;
import com.jovana.campbook.entity.User;
import com.jovana.campbook.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminInitializer implements CommandLineRunner {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final String adminEmail;
    private final String adminPassword;

    public AdminInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder, @Value("${app.admin.email}") String adminEmail,@Value("${app.admin.password}") String adminPassword) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.adminEmail = adminEmail;
        this.adminPassword = adminPassword;
    }

    @Override
    public void run(String... args) throws Exception {
        if(!userRepository.existsByEmail(adminEmail)){
            User admin=new User(adminEmail,passwordEncoder.encode(adminPassword), Role.ADMIN);
             userRepository.save(admin);
        }
    }
}

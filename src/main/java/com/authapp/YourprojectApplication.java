package com.authapp;

import com.authapp.model.User;
import com.authapp.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class YourprojectApplication {

    public static void main(String[] args) {
        SpringApplication.run(YourprojectApplication.class, args);
    }

    @Bean
    public CommandLineRunner demoData(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                User user = new User("admin", passwordEncoder.encode("password"));
                userRepository.save(user);
                System.out.println("Seeded database with user 'admin' and password 'password'");
            }
        };
    }
}
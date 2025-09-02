package com.authapp.service;

import com.authapp.exception.BadCredentialsException;
import com.authapp.repository.UserRepository;
import com.authapp.security.JwtTokenProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtTokenProvider tokenProvider) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenProvider = tokenProvider;
    }

    public String authenticate(String username, String password) {
        logger.info("Attempting authentication for user: {}", username);

        return userRepository.findByUsername(username)
                .filter(user -> passwordEncoder.matches(password, user.getPassword()))
                .map(tokenProvider::generateToken)
                .orElseThrow(() -> {
                    logger.warn("Authentication failed for user: {}", username);
                    return new BadCredentialsException("Invalid username or password");
                });
    }
}
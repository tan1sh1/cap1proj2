package com.authapp.service;

import com.authapp.exception.TooManyRequestsException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class LoginResilienceService {

    private static final Logger logger = LoggerFactory.getLogger(LoginResilienceService.class);
    private final AuthService authService;

    public LoginResilienceService(AuthService authService) {
        this.authService = authService;
    }

    @RateLimiter(name = "loginRateLimiter", fallbackMethod = "loginRateLimitedFallback")
    @CircuitBreaker(name = "loginCircuitBreaker", fallbackMethod = "loginCircuitBreakerFallback")
    public String login(String username, String password) {
        return authService.authenticate(username, password);
    }

    public String loginRateLimitedFallback(String username, String password, Exception e) {
        logger.warn("Rate limit exceeded for user: {}", username);
        throw new TooManyRequestsException("Too many login attempts. Please try again later.");
    }

    public String loginCircuitBreakerFallback(String username, String password, Exception e) {
        logger.error("Circuit breaker opened for login service. Fallback triggered for user: {}", username, e);
        throw new RuntimeException("Login service is currently unavailable. Please try again later.");
    }
}
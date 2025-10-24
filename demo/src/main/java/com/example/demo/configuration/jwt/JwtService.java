package com.example.demo.configuration.jwt;

import org.springframework.security.core.userdetails.UserDetails;

public interface JwtService {
    String extractUsername(String token);

    String creatToken(UserDetails userDetails);

    boolean isTokenValid(String token, UserDetails userDetails);
}

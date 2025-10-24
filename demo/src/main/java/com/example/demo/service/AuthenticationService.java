package com.example.demo.service;

import com.example.demo.model.dto.JwtResponse;
import com.example.demo.model.dto.SignInRequest;
import com.example.demo.model.dto.SignUpRequest;
import com.example.demo.model.dto.UserResponse;
import com.example.demo.model.entity.User;

public interface AuthenticationService {
    User signUp(SignUpRequest signUpRequest);
    UserResponse signIn(SignInRequest signInRequest);
    //JwtResponse refreshToken(RefreshTokenRefresh refreshTokenRefresh);
}

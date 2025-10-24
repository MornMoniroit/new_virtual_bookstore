package com.example.demo.controller;

import com.example.demo.model.dto.JwtResponse;
import com.example.demo.model.dto.SignInRequest;
import com.example.demo.model.dto.SignUpRequest;
import com.example.demo.model.dto.UserResponse;
import com.example.demo.model.entity.User;
import com.example.demo.model.request.PasswordRequest;
import com.example.demo.service.AuthenticationService;
import com.example.demo.serviceImpl.AuthenticationServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationService authenticationService;
    private final AuthenticationServiceImpl authenticationServie;

    @PostMapping("/signUp")
    public ResponseEntity<User> signUp(@RequestBody SignUpRequest signUpRequest){
        return ResponseEntity.ok(authenticationService.signUp(signUpRequest));
    }


    @PostMapping("/signIn")
    public ResponseEntity<UserResponse>signIn(@RequestBody SignInRequest signInRequest){
        return ResponseEntity.ok(authenticationService.signIn(signInRequest));
    }


    @PostMapping("/change-password")
    public ResponseEntity<String> changePassword(@RequestParam String email, @RequestBody PasswordRequest changePasswordRequest) {
        try {
            authenticationServie.changePassword(email, changePasswordRequest);
            return ResponseEntity.ok("Password changed successfully.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}

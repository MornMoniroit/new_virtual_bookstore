package com.example.demo.serviceImpl;

import com.example.demo.configuration.jwt.JwtService;
import com.example.demo.model.dto.SignInRequest;
import com.example.demo.model.dto.SignUpRequest;
import com.example.demo.model.dto.UserResponse;
import com.example.demo.model.entity.User;
import com.example.demo.model.enums.Roles;
import com.example.demo.model.request.PasswordRequest;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtservice;

    public User signUp(SignUpRequest signUpRequest) {
        Optional<User> existingUser = userRepository.findByEmail(signUpRequest.getEmail());
        if (existingUser.isPresent()) {
            throw new IllegalArgumentException("User already registered with this email.");
        }
        if (!signUpRequest.getPassword().matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$")) {
            throw new IllegalArgumentException("Password must be at least eight characters, including one uppercase letter, one lowercase letter, one number, and one special character.");
        }
        User user = new User();
        user.setEmail(signUpRequest.getEmail());
        user.setUsername(signUpRequest.getUsername());
        user.setRoles(Roles.USER);
        user.setPassword(passwordEncoder.encode(signUpRequest.getPassword()));
        user.setAddress(signUpRequest.getAddress());
        user.setPhone_number(signUpRequest.getPhone_number());

        return userRepository.save(user);
    }


    public UserResponse signIn(SignInRequest signInRequest) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(signInRequest.getEmail(), signInRequest.getPassword()));
        var user = userRepository.findByEmail(signInRequest.getEmail()).orElseThrow(() -> new IllegalArgumentException("invalid email and password"));
        var jwt = jwtservice.creatToken(user);
        return UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .token(jwt)
                .roles(user.getRoles())
                .username(user.getUsername())
                .build();
    }

    public void changePassword(String email, PasswordRequest request) {
        Optional<User> optionalUser = userRepository.findByEmail(email);

        if (!optionalUser.isPresent()) {
            throw new IllegalArgumentException("User not found.");
        }
        User user = optionalUser.get();
        if (!passwordEncoder.matches(request.getOldPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Old password is incorrect.");
        }
        if (!request.getNewPassword().matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$")) {
            throw new IllegalArgumentException("Password must be at least eight characters, including one uppercase letter, one lowercase letter, number, and one special character.");
        }
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }
}

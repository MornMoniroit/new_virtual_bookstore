package com.example.demo.service;

import com.example.demo.model.dto.UserDto;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

public interface UserService {
    UserDetailsService userDetailsService();
    UserDto getLoginInUser();

    List<UserDto> getAllUser();

    UserDto getUserById(Integer id);

}

package com.example.demo.serviceImpl;

import com.example.demo.model.dto.UserDto;
import com.example.demo.model.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
import org.webjars.NotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    @Override
    public UserDetailsService userDetailsService() {
        return new UserDetailsService() {
            @Override
            public UserDetails loadUserByUsername(String username) throws InternalAuthenticationServiceException {
                return userRepository.findByEmail(username).orElseThrow(()->new NotFoundException("user not found"));
            }
        };
    }


    @Override
    public UserDto getLoginInUser() {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return toDto(user);
    }

    @Override
    public List<UserDto> getAllUser() {
        List<User> user = userRepository.findAll();
        return user.stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public UserDto getUserById(Integer id) {
        User user = userRepository.findById(id).orElseThrow(()-> new RuntimeException("User not found"));
        return toDto(user);
    }

    public UserDto toDto (User user){
        UserDto userDto= new UserDto();
        userDto.setUsername(user.getUsername());
        userDto.setId(user.getId());
        userDto.setEmail(user.getEmail());
        userDto.setRoles(user.getRoles());
        return userDto;
    }
}

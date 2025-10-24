package com.example.demo.model.dto;

import com.example.demo.model.enums.Roles;
import lombok.Builder;
import lombok.Data;

import javax.management.relation.Role;

@Data
@Builder
public class UserResponse {

    private Integer id;
    private String username;
    private String email;
    private String password;
    private String phone_number;
    private String address;
    private Roles roles;
    String token;
}

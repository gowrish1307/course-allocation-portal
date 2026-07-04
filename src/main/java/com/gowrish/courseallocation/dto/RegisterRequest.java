package com.gowrish.courseallocation.dto;

import com.gowrish.courseallocation.entity.Role;
import lombok.Data;

@Data
public class RegisterRequest {

    private String email;

    private String password;

    private Role role;
}
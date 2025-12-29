package com.example.accountservice.mapper;

import com.example.accountservice.domain.User;
import com.example.accountservice.dto.response.UserResponse;

public class UserMapper {

    public static UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }
}

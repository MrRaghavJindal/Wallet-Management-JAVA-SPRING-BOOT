package com.example.wallet_management.mapper;

import com.example.wallet_management.dto.user.UserRequestDto;
import com.example.wallet_management.dto.user.UserResponseDto;
import com.example.wallet_management.model.User;

public class UserMapper {

    public static User toEntity(UserRequestDto dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setBalance(dto.getBalance());
        return user;
    }

    public static UserResponseDto toResponseDto(User user) {
        UserResponseDto dto = new UserResponseDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setBalance(user.getBalance());
        return dto;
    }
}

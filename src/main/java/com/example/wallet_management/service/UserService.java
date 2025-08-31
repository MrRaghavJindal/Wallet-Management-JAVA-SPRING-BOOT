package com.example.wallet_management.service;

import com.example.wallet_management.dto.user.UserRequestDto;
import com.example.wallet_management.dto.user.UserResponseDto;
import com.example.wallet_management.exception.ApiException;
import com.example.wallet_management.mapper.UserMapper;
import com.example.wallet_management.model.User;
import com.example.wallet_management.reposervice.UserRepoService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import java.util.Optional;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Service
public class UserService {

    private final UserRepoService userRepoService;
    private static final Logger log = LogManager.getLogger(UserService.class);

    public UserService(UserRepoService userRepoService) {
        this.userRepoService = userRepoService;
    }

    public UserResponseDto createUser(UserRequestDto userRequestDTO) {
        log.info("Attempting to create user with email: " + userRequestDTO.getEmail());

        Optional<User> existingUser = userRepoService.findByEmail(userRequestDTO.getEmail());
        if (existingUser.isPresent()) {
            log.warn("User already exists with email: " + userRequestDTO.getEmail());
            throw new ApiException("Email already exists");
        }

        User user = UserMapper.toEntity(userRequestDTO);
        User savedUser = userRepoService.save(user);

        if (savedUser != null) {
            log.info("User created successfully with ID: " + savedUser.getId());
        } else {
            log.error("User creation failed for email: " + userRequestDTO.getEmail());
        }

        return UserMapper.toResponseDto(savedUser);
    }

    public List<UserResponseDto> getAllUsers() {
        log.info("Fetching all users from database");

        List<UserResponseDto> users = userRepoService.findAll()
                .stream()
                .map(UserMapper::toResponseDto)
                .collect(Collectors.toList());

        log.debug("Total users fetched: " + users.size());
        return users;
    }

    public UserResponseDto getUserById(Long id) {
        log.info("Fetching user with ID: " + id);

        User user = userRepoService.findById(id)
                .orElseThrow(() -> {
                    log.error("User not found with ID: " + id);
                    return new ApiException("User not found with id: " + id);
                });

        log.debug("User fetched successfully: " + user);
        UserResponseDto response = UserMapper.toResponseDto(user);

        log.info("Returning UserResponseDto for ID: " + id);
        return response;
    }
}
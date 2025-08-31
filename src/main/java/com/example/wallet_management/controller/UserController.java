package com.example.wallet_management.controller;

import com.example.wallet_management.dto.user.UserRequestDto;
import com.example.wallet_management.dto.user.UserResponseDto;
import com.example.wallet_management.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserResponseDto createUser(@Valid @RequestBody UserRequestDto userRequestDTO) {
        log.info("POST /users called with email={}", userRequestDTO.getEmail());
        UserResponseDto response = userService.createUser(userRequestDTO);
        log.info("User created successfully with id={}", response.getId());
        return response;
    }

    @GetMapping
    public List<UserResponseDto> getAllUsers() {
        log.info("GET /users called");
        List<UserResponseDto> users = userService.getAllUsers();
        log.info("Returning {} users", users.size());
        return users;
    }

    @GetMapping("/{id}")
    public UserResponseDto getUserById(@PathVariable Long id) {
        log.info("GET /users/{} called", id);
        UserResponseDto response = userService.getUserById(id);
        log.info("User fetched successfully: id={}", id);
        return response;
    }
}

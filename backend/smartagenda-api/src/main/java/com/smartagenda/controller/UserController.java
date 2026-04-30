package com.smartagenda.controller;

import com.smartagenda.dto.UserResponseDTO;
import com.smartagenda.entity.User;
import com.smartagenda.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

  @GetMapping
public List<UserResponseDTO> getAll() {
    return service.getAll();
}

    @PostMapping
    public User create(@RequestBody User user) {
        return service.create(user);
    }
}
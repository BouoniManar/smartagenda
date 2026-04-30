package com.smartagenda.service;

import com.smartagenda.dto.UserResponseDTO;
import com.smartagenda.entity.User;
import com.smartagenda.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

   public List<UserResponseDTO> getAll() {

    return repo.findAll().stream().map(user -> {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        return dto;
    }).toList();
}

    public User create(User user) {
        return repo.save(user);
    }
}
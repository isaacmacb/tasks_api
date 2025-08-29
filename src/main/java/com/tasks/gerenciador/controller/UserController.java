package com.tasks.gerenciador.controller;

import com.tasks.gerenciador.entity.UserEntity;
import com.tasks.gerenciador.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Criar usuário
    @PostMapping
    public UserEntity createUser(@RequestBody UserEntity user) {
        return userRepository.save(user);
    }

    // Listar todos os usuários
    @GetMapping
    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }

    // Buscar usuário por ID
    @GetMapping("/{id}")
    public UserEntity getUserById(@PathVariable UUID id) {
        return userRepository.findById(id).orElse(null);
    }
}

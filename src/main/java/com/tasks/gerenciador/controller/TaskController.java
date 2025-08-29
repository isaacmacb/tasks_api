package com.tasks.gerenciador.controller;

import com.tasks.gerenciador.entity.TaskEntity;
import com.tasks.gerenciador.entity.UserEntity;
import com.tasks.gerenciador.repository.TaskRepository;
import com.tasks.gerenciador.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskController(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/{userId}")
    public List<TaskEntity> getMyTasks(@PathVariable UUID userId) {
        return taskRepository.findByUserId(userId);
    }

    @PostMapping
    public TaskEntity createTask(@RequestBody TaskEntity task) {
        UUID userId = task.getUser().getId();

        // busca o usuário existente no banco
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        // seta o usuário "gerenciado" na Task
        task.setUser(user);

        return taskRepository.save(task);
    }
}

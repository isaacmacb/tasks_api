package com.tasks.gerenciador.controller;

import com.tasks.gerenciador.entity.TaskEntity;
import com.tasks.gerenciador.repository.TaskRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @GetMapping("/{userId}")
    public List<TaskEntity> getTasksByUser(@PathVariable UUID userId) {
        return taskRepository.findByUserId(userId);
    }

    @PostMapping
    public TaskEntity createTask(@RequestBody TaskEntity task) {
        return taskRepository.save(task);
    }
}

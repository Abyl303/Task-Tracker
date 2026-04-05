package com.example.taskTracker1.service;


import com.example.taskTracker1.model.*;
import com.example.taskTracker1.repository.SprintRepository;
import com.example.taskTracker1.repository.TaskRepository;
import com.example.taskTracker1.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepo;
    private final UserRepository userRepo;
    private final SprintRepository sprintRepo;

    public TaskService(TaskRepository taskRepo, UserRepository userRepo, SprintRepository sprintRepo) {
        this.taskRepo = taskRepo;
        this.userRepo = userRepo;
        this.sprintRepo = sprintRepo;
    }

    public Tasks createTask(String name, String description, TaskStatus status, TaskPriority priority, int points) {
        Tasks task = new Tasks(name, description, status, priority, points);
        return taskRepo.save(task);
    }

    public Tasks assignUser(long taskId, long userId) {
        Tasks task = requireTask(taskId);
        User user = requireUser(userId);

        task.setUser(user);
        return taskRepo.save(task);
    }

    public Tasks moveToSprint(long taskId, long sprintId) {
        Tasks task = requireTask(taskId);
        Sprint sprint = requireSprint(sprintId);

        task.setSprint(sprint);
        return taskRepo.save(task);
    }

    public Tasks changeStatus(long taskId, TaskStatus status) {
        Tasks task = requireTask(taskId);
        task.setStatus(status);
        return taskRepo.save(task);
    }

    public List<Tasks> getTasks(){
        return taskRepo.findAll();
    }

    private Tasks requireTask(long taskId) {
        return taskRepo.findById(taskId)
                .orElseThrow(() -> new IllegalArgumentException("Task not found: " + taskId));
    }

    private User requireUser(long userId) {
        return userRepo.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("user not found: " + userId));
    }

    private Sprint requireSprint(long sprintId) {
        return sprintRepo.findById(sprintId)
                .orElseThrow(() -> new IllegalArgumentException("sprint not found: " + sprintId));
    }


}

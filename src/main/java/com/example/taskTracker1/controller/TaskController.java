package com.example.taskTracker1.controller;

import com.example.taskTracker1.model.TaskStatus;
import com.example.taskTracker1.model.Tasks;
import com.example.taskTracker1.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService service;

    public TaskController(TaskService service){
        this.service=service;
    }

    @GetMapping
    public List<Tasks> getTasks(){
        return service.getTasks();
    }

    @PostMapping
    public Tasks createTask(@RequestBody Tasks task){
        return service.createTask(
                task.getName(),
                task.getDescription(),
                task.getStatus(),
                task.getPriority(),
                task.getPoints()
        );
    }

    @PatchMapping("/{taskId}/assign/{userId}")
    public Tasks assignUser(@PathVariable long taskId, @PathVariable long userId){
        return service.assignUser(taskId, userId);
    }

    @PatchMapping("/{taskId}/sprint/{sprintId}")
    public Tasks moveToSprint(@PathVariable long taskId, @PathVariable long sprintId){
        return service.moveToSprint(taskId, sprintId);
    }

    @PatchMapping("/{taskId}/status/{status}")
    public Tasks changeStatus(@PathVariable long taskId,@PathVariable TaskStatus status){
        return service.changeStatus(taskId, status);
    }
}

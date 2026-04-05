package com.example.taskTracker1.controller;

import com.example.taskTracker1.model.Sprint;
import com.example.taskTracker1.model.Tasks;
import com.example.taskTracker1.repository.SprintRepository;
import com.example.taskTracker1.service.SprintService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sprints")
public class SprintController {
    private final SprintService service;

    public SprintController(SprintService service){
        this.service=service;
    }

    @PostMapping
    public Sprint createSprint(@RequestBody Sprint sprint){
        return service.createSprint(
                sprint.getName(),
                sprint.getStatus()
        );
    }

    @GetMapping
    public List<Sprint> getAll(){
        return service.getSprints();
    }

    @GetMapping("/{id}")
    public Sprint getById(@PathVariable long id) {
        return service.getSprintById(id);
    }
}

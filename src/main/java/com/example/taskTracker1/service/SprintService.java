package com.example.taskTracker1.service;

import com.example.taskTracker1.model.Sprint;
import com.example.taskTracker1.model.TaskSprint;
import com.example.taskTracker1.repository.SprintRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SprintService {
    private final SprintRepository sprintRepo;

    public SprintService(SprintRepository sprintRepo){
        this.sprintRepo=sprintRepo;
    }

    public Sprint createSprint(String name, TaskSprint status) {
        Sprint sprintObj = new Sprint(name, status);
        return sprintRepo.save(sprintObj);
    }

    public List<Sprint> getSprints(){
        return sprintRepo.findAll();
    }

    public Sprint getSprintById(long id){
        return sprintRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("sprint not found: " + id));
    }
}

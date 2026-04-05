package com.example.taskTracker1.repository;

import com.example.taskTracker1.model.Tasks;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Tasks, Long> {
}

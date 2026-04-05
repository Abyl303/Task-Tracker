package com.example.taskTracker1.repository;

import com.example.taskTracker1.model.Sprint;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SprintRepository extends JpaRepository<Sprint, Long> {

}

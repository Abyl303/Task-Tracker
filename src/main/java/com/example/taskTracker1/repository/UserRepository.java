package com.example.taskTracker1.repository;

import com.example.taskTracker1.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}

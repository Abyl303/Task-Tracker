package com.example.taskTracker1.service;

import com.example.taskTracker1.model.User;
import com.example.taskTracker1.model.UserRole;
import com.example.taskTracker1.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepo;

    public UserService(UserRepository userRepo){
        this.userRepo=userRepo;
    }

    public User createUser(String name, UserRole role) {
        User user = new User(name, role);
        return userRepo.save(user);
    }

    public List<User> getUsers(){
        return userRepo.findAll();
    }

    public User getUserById(long id){
        return userRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("user not found: " + id));
    }
}

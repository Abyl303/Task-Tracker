package com.example.taskTracker1.controller;
import com.example.taskTracker1.model.User;
import com.example.taskTracker1.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService service;

    public UserController(UserService service){
        this.service=service;
    }

    @PostMapping
    public User createUser(@RequestBody User user){
        return service.createUser(
                user.getName(),
                user.getRole()
        );
    }

    @GetMapping
    public List<User> getAll(){
        return service.getUsers();
    }

    @GetMapping("/{id}")
    public User getById(@PathVariable long id) {
        return service.getUserById(id);
    }
}

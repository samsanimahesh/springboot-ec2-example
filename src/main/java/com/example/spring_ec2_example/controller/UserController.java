package com.example.spring_ec2_example.controller;

import com.example.spring_ec2_example.models.UserDTO;
import com.example.spring_ec2_example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/all")
    public List<UserDTO> getUsers() {
        return userService.getUsers();
    }

    @GetMapping("/{id}")
    public UserDTO getUserById(@PathVariable String id) {
        return userService.getUserById(id);
    }

    @PostMapping("/create")
    public UserDTO createUser(@RequestBody UserDTO user) {
        return userService.createUser(user);
    }
}

package com.example.spring_ec2_example.service;

import com.example.spring_ec2_example.models.UserDTO;

import java.util.List;

public interface UserService {

    List<UserDTO> getUsers();

    UserDTO getUserById(String id);

    UserDTO createUser(UserDTO user);
}

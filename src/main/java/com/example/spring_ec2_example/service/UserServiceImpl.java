package com.example.spring_ec2_example.service;

import com.example.spring_ec2_example.entities.UserEntity;
import com.example.spring_ec2_example.models.UserDTO;
import com.example.spring_ec2_example.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {


    @Autowired
    private UserRepository userRepository;
    @Override
    public List<UserDTO> getUsers() {
        List<UserEntity> users = userRepository.findAll();
        return users.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public UserDTO getUserById(String id) {
        UserEntity user = userRepository.findById(id).orElse(null);
        return Optional.ofNullable(user).map(this::convertToDTO).orElse(null);
    }

    @Override
    public UserDTO createUser(UserDTO user) {
        UserEntity userEntity = new UserEntity();
        userEntity.setId(user.getId());
        userEntity.setName(user.getName());
        userEntity.setEmail(user.getEmail());
        UserEntity savedUser = userRepository.save(userEntity);
        return convertToDTO(savedUser);
    }

    private UserDTO convertToDTO(UserEntity user) {
        return UserDTO.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }
}

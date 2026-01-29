package com.seleniumexpress.service;

import com.seleniumexpress.dto.UserRequest;
import com.seleniumexpress.dto.UserResponse;
import com.seleniumexpress.entity.User;
import com.seleniumexpress.exception.ResourceNotFoundException;
import com.seleniumexpress.mapper.UserMapper;
import com.seleniumexpress.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // CREATE
    public UserResponse createUser(UserRequest userRequest) {
        User user = UserMapper.mapToEntity(userRequest);
        User savedUser = userRepository.save(user);
        return UserMapper.mapToDto(savedUser);
    }

    // GET BY ID
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + id));

        return UserMapper.mapToDto(user);
    }

    // GET ALL
    public List<UserResponse> getUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserMapper::mapToDto)
                .toList();
    }

    // DELETE BY ID
    public void deleteUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + id));

        userRepository.delete(user);
    }

    // FULL UPDATE
    public UserResponse updateUserById(Long id, UserRequest userRequest) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + id));

        // Full update (business logic here)
        user.setName(userRequest.name());
        user.setEmail(userRequest.email());

        User updatedUser = userRepository.save(user);
        return UserMapper.mapToDto(updatedUser);
    }

    // PARTIAL UPDATE (PATCH)
    public UserResponse partialUpdateUserById(Long id, UserRequest userRequest) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + id));

        // Partial update (business logic here)
        if (userRequest.name() != null) {
            user.setName(userRequest.name());
        }
        if (userRequest.email() != null) {
            user.setEmail(userRequest.email());
        }

        User updatedUser = userRepository.save(user);
        return UserMapper.mapToDto(updatedUser);
    }
}

package com.fitness.userservice.service;

import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserResponse;
import com.fitness.userservice.model.User;
import com.fitness.userservice.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;


    public UserResponse register(@Valid RegisterRequest request) {

        if(userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        User savedUser = userRepository.save(user);
        UserResponse resp = new UserResponse();
        resp.setEmail(savedUser.getEmail());
        resp.setPassword(savedUser.getPassword());
        resp.setId(savedUser.getId());
        resp.setLastName(savedUser.getLastName());
        resp.setFirstName(savedUser.getFirstName());
        resp.setCreatedAt(savedUser.getCreatedAt());
        resp.setUpdatedAt(savedUser.getUpdatedAt());

        return resp;
    }

    public UserResponse getUserProfile(String userId) {
    User savedUser = userRepository.findById(userId).orElseThrow(
            ()-> new RuntimeException("User Not Found")
    );
        UserResponse resp = new UserResponse();
        resp.setEmail(savedUser.getEmail());
        resp.setPassword(savedUser.getPassword());
        resp.setId(savedUser.getId());
        resp.setLastName(savedUser.getLastName());
        resp.setFirstName(savedUser.getFirstName());
        resp.setCreatedAt(savedUser.getCreatedAt());
        resp.setUpdatedAt(savedUser.getUpdatedAt());

        return resp;
    }
}

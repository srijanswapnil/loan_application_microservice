package com.example.user_service.service;

import com.example.user_service.dto.UserRequestDto;
import com.example.user_service.dto.UserResponseDto;
import com.example.user_service.entity.User;
import com.example.user_service.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    UserService(UserRepository userRepository){

        this.userRepository=userRepository;

    }


    public UserResponseDto createUser(UserRequestDto request) {
        User user = new User();
        user.setName(request.name());
        user.setEmail(request.email());
        user.setAddress(request.address());
        user.setCreditScore(request.creditScore());
        user.setSalary(request.salary());

        return toResponseDto(userRepository.save(user));
    }

  

    public UserResponseDto getUserById(Long id) {
        return userRepository.findById(id).map(this::toResponseDto).orElse(null);
    }

    public UserResponseDto updateUser(Long id, UserRequestDto user) {
        User existingUser = userRepository.findById(id).orElse(null);

        if (existingUser == null) {
            return null;
        }

        existingUser.setName(user.name());
        existingUser.setEmail(user.email());
        existingUser.setAddress(user.address());
        existingUser.setCreditScore(user.creditScore());
        existingUser.setSalary(user.salary());
        return toResponseDto(userRepository.save(existingUser));
    }

    public boolean deleteUser(Long id){
        if(!userRepository.existsById(id)){
            return false;
        }
        userRepository.deleteById(id);
        return true;
    }



    private UserResponseDto toResponseDto(User user) {
        return new UserResponseDto(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getAddress(),
                user.getCreditScore(),
                user.getSalary()
        );
    }
}

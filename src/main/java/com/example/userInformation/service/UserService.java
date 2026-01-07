package com.example.userInformation.service;

import com.example.userInformation.dto.UserDTO;
import com.example.userInformation.entity.User;
import com.example.userInformation.mapper.UserMapper;
import com.example.userInformation.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserRepo userRepo;

    public UserDTO addUser(UserDTO userDTO) {
        User savedUser = userRepo.save(UserMapper.INSTANCE.toUser(userDTO));
        return  UserMapper.INSTANCE.toUserDTO(savedUser);
    }

    public UserDTO fetchUserById(Integer userId) {
        Optional<User> byId = userRepo.findById(userId);
        if(byId.isPresent())
            return UserMapper.INSTANCE.toUserDTO(byId.get());
        else
            return null;
    }
}

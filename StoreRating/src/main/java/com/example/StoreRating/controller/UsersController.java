package com.example.StoreRating.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.StoreRating.dto.PasswordDto;
import com.example.StoreRating.entity.Users;
import com.example.StoreRating.repositry.UserRepository;

@RestController
@RequestMapping("/user")
public class UsersController {

    @Autowired
    private UserRepository userRepository;

    @PutMapping("/password")
    public Users changePassword(
            @RequestBody PasswordDto dto) {

        Users user =
                userRepository.findByEmail(
                        dto.getEmail());

        if(user == null){
            throw new RuntimeException(
                    "User Not Found");
        }

        user.setPassword(
                dto.getPassword());

        return userRepository.save(user);
    }
}
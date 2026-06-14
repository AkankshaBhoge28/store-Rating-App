package com.example.StoreRating.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.StoreRating.Enum.Role;
import com.example.StoreRating.dto.ResgisterReq;
import com.example.StoreRating.entity.Users;
import com.example.StoreRating.repositry.UserRepository;

@Service
public class AuthService {
	@Autowired
    private UserRepository userRepository;

    public Users register(ResgisterReq request) {

        Users user = new Users();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setAddress(request.getAddress());
        user.setPassword(request.getPassword());

        user.setRole(Role.USER);

        return userRepository.save(user);
    }
}

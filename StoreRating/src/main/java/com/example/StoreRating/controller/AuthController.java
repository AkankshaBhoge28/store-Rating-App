package com.example.StoreRating.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.StoreRating.dto.LoginReq;
import com.example.StoreRating.dto.ResgisterReq;
import com.example.StoreRating.entity.Users;
import com.example.StoreRating.service.AuthService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/auth")
public class AuthController {
	@Autowired
    private AuthService authService;

    @PostMapping("/register")
    public Users register(
            @RequestBody ResgisterReq request){

        return authService.register(request);
    }
    @PostMapping("/login")
    public Users login(
            @org.springframework.web.bind.annotation.RequestBody
            LoginReq request){

        return authService.login(
                request.getEmail(),
                request.getPassword());
    }
}

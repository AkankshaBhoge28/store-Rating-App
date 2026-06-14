package com.example.StoreRating.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.StoreRating.dto.OwnerDashboardDto;
import com.example.StoreRating.service.OwnerService;

@RestController
@RequestMapping("/owner")
public class OwnerController {
	@Autowired
    private OwnerService ownerService;

    @GetMapping("/dashboard/{ownerId}")
    public OwnerDashboardDto dashboard(
            @PathVariable Long ownerId){

        return ownerService.dashboard(
                ownerId);
    }
}

package com.example.StoreRating.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.StoreRating.dto.RatingReq;
import com.example.StoreRating.entity.Rating;
import com.example.StoreRating.service.RatingService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/rating")
public class RatingController {
	@Autowired
    private RatingService ratingService;

    @PostMapping("/submit")
    public Rating submitRating(
            @RequestBody RatingReq request){

        return ratingService.submitRating(
                request.getUserId(),
                request.getStoreId(),
                request.getRating());
    }

    @GetMapping("/average/{storeId}")
    public Double average(
            @PathVariable Long storeId){

        return ratingService
                .getAverageRating(storeId);
    }
}

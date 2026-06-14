package com.example.StoreRating.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.StoreRating.dto.OwnerDashboardDto;
import com.example.StoreRating.repositry.RatingRepository;

@Service
public class OwnerService {
	 @Autowired
	    private RatingRepository ratingRepository;

	    public OwnerDashboardDto dashboard(
	            Long ownerId){

	        OwnerDashboardDto dto =
	                new OwnerDashboardDto();

	        dto.setAverageRating(
	                ratingRepository
	                .averageByOwner(ownerId));

	        dto.setRatings(
	                ratingRepository
	                .getRatingsByOwner(ownerId));

	        return dto;
	    }
}

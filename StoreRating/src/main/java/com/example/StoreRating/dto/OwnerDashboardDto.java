package com.example.StoreRating.dto;

import java.util.List;

import com.example.StoreRating.entity.Rating;

public class OwnerDashboardDto {
	 private Double averageRating;

	    private List<Rating> ratings;

	    public Double getAverageRating() {
	        return averageRating;
	    }

	    public void setAverageRating(
	            Double averageRating) {
	        this.averageRating = averageRating;
	    }

	    public List<Rating> getRatings() {
	        return ratings;
	    }

	    public void setRatings(
	            List<Rating> ratings) {
	        this.ratings = ratings;
	    }
}

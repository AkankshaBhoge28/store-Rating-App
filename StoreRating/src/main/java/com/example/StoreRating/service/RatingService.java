package com.example.StoreRating.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.StoreRating.entity.Rating;
import com.example.StoreRating.entity.Store;
import com.example.StoreRating.entity.Users;
import com.example.StoreRating.repositry.RatingRepository;
import com.example.StoreRating.repositry.StoreRepository;
import com.example.StoreRating.repositry.UserRepository;

@Service
public class RatingService {
	 @Autowired
	    private RatingRepository ratingRepository;

	    @Autowired
	    private UserRepository userRepository;

	    @Autowired
	    private StoreRepository storeRepository;

	    public Rating submitRating(
	            Long userId,
	            Long storeId,
	            Integer ratingValue) {

	        Optional<Rating> existing =
	                ratingRepository
	                .findByUserIdAndStoreId(
	                        userId,
	                        storeId);

	        if(existing.isPresent()) {

	            Rating rating = existing.get();
	            rating.setRating(ratingValue);

	            return ratingRepository.save(rating);
	        }

	        Users user =
	                userRepository.findById(userId)
	                .orElseThrow();

	        Store store =
	                storeRepository.findById(storeId)
	                .orElseThrow();

	        Rating rating = new Rating();

	        rating.setUser(user);
	        rating.setStore(store);
	        rating.setRating(ratingValue);

	        return ratingRepository.save(rating);
	    }

	    public Double getAverageRating(Long storeId) {

	        return ratingRepository
	                .getAverageRating(storeId);
	    }
}

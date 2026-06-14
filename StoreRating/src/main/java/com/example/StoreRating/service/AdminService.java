package com.example.StoreRating.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.StoreRating.dto.DashboardDto;
import com.example.StoreRating.entity.Store;
import com.example.StoreRating.entity.Users;
import com.example.StoreRating.repositry.RatingRepository;
import com.example.StoreRating.repositry.StoreRepository;
import com.example.StoreRating.repositry.UserRepository;

@Service
public class AdminService {
	@Autowired
    private UserRepository userRepository;

    @Autowired
    private StoreRepository storeRepository;

    @Autowired
    private RatingRepository ratingRepository;

    public DashboardDto dashboard(){

        DashboardDto dto =
                new DashboardDto();

        dto.setTotalUsers(
                userRepository.count());

        dto.setTotalStores(
                storeRepository.count());

        dto.setTotalRatings(
                ratingRepository.count());

        return dto;
    }

    public List<Users> getUsers(){
        return userRepository.findAll();
    }
    
    public List<Store> getStores(){
        return storeRepository.findAll();
    }
    public Store addStore(Store store){

        return storeRepository.save(store);
    }
}

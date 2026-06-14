package com.example.StoreRating.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.StoreRating.entity.Store;
import com.example.StoreRating.repositry.StoreRepository;

@Service
public class StoreService {
	  @Autowired
	    private StoreRepository storeRepository;

	    public List<Store> getAllStores() {

	        return storeRepository.findAll();
	    }

	    public List<Store> searchStore(String name) {

	        return storeRepository
	                .findByNameContainingIgnoreCase(name);
	    }
}

package com.example.StoreRating.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.StoreRating.entity.Store;
import com.example.StoreRating.repositry.StoreRepository;
import com.example.StoreRating.service.StoreService;

@RestController
@RequestMapping("/store")
public class StoreContoller {
	@Autowired
    private StoreService storeService;
		@Autowired
		private StoreRepository storerepository;
    @GetMapping("/all")
    public List<Store> getAllStores(){

        return storeService.getAllStores();
    }

    @GetMapping("/search")
    public List<Store> searchStore(
            @RequestParam String name){

        return storeService.searchStore(name);
    }
    @GetMapping("/address")
    public List<Store> address(
            @RequestParam String address){

        return storerepository.findByAddressContainingIgnoreCase(address);
    }
}

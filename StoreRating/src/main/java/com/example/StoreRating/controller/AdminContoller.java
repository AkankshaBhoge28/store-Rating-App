package com.example.StoreRating.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.StoreRating.Enum.Role;
import com.example.StoreRating.dto.DashboardDto;
import com.example.StoreRating.entity.Store;
import com.example.StoreRating.entity.Users;
import com.example.StoreRating.repositry.UserRepository;
import com.example.StoreRating.service.AdminService;

@RestController
@RequestMapping("/admin")
public class AdminContoller {
	 @Autowired
	    private AdminService adminService;
	 	@Autowired
	 	private UserRepository userrepository;
	    @GetMapping("/dashboard")
	    public DashboardDto dashboard(){

	        return adminService.dashboard();
	    }

	    @GetMapping("/users")
	    public List<Users> users(){

	        return adminService.getUsers();
	    }

	    @GetMapping("/stores")
	    public List<Store> stores(){

	        return adminService.getStores();
	    }
	    @PostMapping("/store")
	    public Store addStore(
	            @RequestBody Store store){

	        return adminService.addStore(store);
	    }
	    @GetMapping("/users/role")
	    public List<Users> usersByRole(
	            @RequestParam Role role){

	    	 return userrepository.findByRole(role);
	    }
}


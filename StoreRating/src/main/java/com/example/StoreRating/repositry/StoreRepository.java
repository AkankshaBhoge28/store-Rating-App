package com.example.StoreRating.repositry;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.StoreRating.entity.Store;

@Repository
public interface StoreRepository  extends JpaRepository<Store, Long>{
	 List<Store> findByNameContainingIgnoreCase(String name);

	    List<Store> findByAddressContainingIgnoreCase(String address);
}

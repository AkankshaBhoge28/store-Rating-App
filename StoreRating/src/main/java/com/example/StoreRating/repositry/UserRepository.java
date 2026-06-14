package com.example.StoreRating.repositry;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.StoreRating.Enum.Role;
import com.example.StoreRating.entity.Users;

@Repository
public interface UserRepository extends JpaRepository<Users, Long>{
	  Users findByEmail(String email);
    List<Users> findByRole(Role role);

    List<Users> findByNameContainingIgnoreCase(String name);

}

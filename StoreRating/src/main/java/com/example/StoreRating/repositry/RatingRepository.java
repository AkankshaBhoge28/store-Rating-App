package com.example.StoreRating.repositry;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.StoreRating.entity.Rating;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long>{
	Optional<Rating> findByUserIdAndStoreId(
            Long userId,
            Long storeId);

    List<Rating> findByStoreId(Long storeId);

    Long countByStoreId(Long storeId);

    @Query("""
    SELECT AVG(r.rating)
    FROM Rating r
    WHERE r.store.id=:storeId
    """)
    Double getAverageRating(Long storeId);
    
    @Query("""
    		SELECT r
    		FROM Rating r
    		WHERE r.store.owner.id=:ownerId
    		""")
    		List<Rating> getRatingsByOwner(
    		        Long ownerId);
    
    @Query("""
    		SELECT AVG(r.rating)
    		FROM Rating r
    		WHERE r.store.owner.id=:ownerId
    		""")
    		Double averageByOwner(
    		        Long ownerId);
}

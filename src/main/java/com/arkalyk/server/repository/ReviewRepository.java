package com.arkalyk.server.repository;

import com.arkalyk.server.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByPlaceIdOrderByCreatedAtDesc(Long placeId);
    List<Review> findByUsername(String username);
    List<Review> findAllByOrderByCreatedAtDesc();

    @Query("SELECT AVG(r.stars) FROM Review r WHERE r.placeId = :placeId")
    Double calculateAverageRating(@Param("placeId") Long placeId);
}

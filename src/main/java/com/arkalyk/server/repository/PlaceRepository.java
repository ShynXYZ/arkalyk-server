package com.arkalyk.server.repository;

import com.arkalyk.server.model.Place;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlaceRepository extends JpaRepository<Place, Long> {

    List<Place> findByCategory(Place.Category category);

    @Query("SELECT p FROM Place p WHERE " +
           "LOWER(p.title) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(p.description) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Place> searchPlaces(@Param("query") String query);

    @Query("SELECT p FROM Place p ORDER BY p.rating DESC")
    List<Place> findTopRated();

    @Query("SELECT p FROM Place p WHERE p.rating >= :minRating ORDER BY p.rating DESC")
    List<Place> findByMinRating(@Param("minRating") double minRating);
}

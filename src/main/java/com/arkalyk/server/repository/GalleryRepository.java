package com.arkalyk.server.repository;

import com.arkalyk.server.model.Gallery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GalleryRepository extends JpaRepository<Gallery, Long> {
    List<Gallery> findByCategory(Gallery.Category category);
    List<Gallery> findByPlaceId(Long placeId);
}

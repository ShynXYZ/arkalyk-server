package com.arkalyk.server.controller;

import com.arkalyk.server.dto.ApiResponse;
import com.arkalyk.server.model.Gallery;
import com.arkalyk.server.repository.GalleryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gallery")
@RequiredArgsConstructor
public class GalleryController {

    private final GalleryRepository galleryRepository;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Gallery>>> getGallery(
            @RequestParam(required = false) String category) {
        List<Gallery> items;
        if (category != null && !category.isEmpty()) {
            try {
                Gallery.Category cat = Gallery.Category.valueOf(category.toUpperCase());
                items = galleryRepository.findByCategory(cat);
            } catch (IllegalArgumentException e) {
                items = galleryRepository.findAll();
            }
        } else {
            items = galleryRepository.findAll();
        }
        return ResponseEntity.ok(ApiResponse.ok(items));
    }

    @GetMapping("/place/{placeId}")
    public ResponseEntity<ApiResponse<List<Gallery>>> getByPlace(@PathVariable Long placeId) {
        return ResponseEntity.ok(ApiResponse.ok(galleryRepository.findByPlaceId(placeId)));
    }
}

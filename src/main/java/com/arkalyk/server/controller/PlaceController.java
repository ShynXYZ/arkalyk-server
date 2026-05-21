package com.arkalyk.server.controller;

import com.arkalyk.server.dto.ApiResponse;
import com.arkalyk.server.dto.PlaceDto;
import com.arkalyk.server.model.Place;
import com.arkalyk.server.repository.UserRepository;
import com.arkalyk.server.service.PlaceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/places")
@RequiredArgsConstructor
public class PlaceController {

    private final PlaceService placeService;
    private final UserRepository userRepository;

    @GetMapping
    public ResponseEntity<ApiResponse<List<PlaceDto>>> getAllPlaces(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String search,
            Principal principal) {

        Long userId = getUserId(principal);

        List<PlaceDto> places;
        if (search != null && !search.isEmpty()) {
            places = placeService.search(search, userId);
        } else if (category != null && !category.isEmpty()) {
            places = placeService.getByCategory(category, userId);
        } else {
            places = placeService.getAllPlaces(userId);
        }
        return ResponseEntity.ok(ApiResponse.ok(places));
    }

    @GetMapping("/top")
    public ResponseEntity<ApiResponse<List<PlaceDto>>> getTopRated(Principal principal) {
        return ResponseEntity.ok(ApiResponse.ok(placeService.getTopRated(getUserId(principal))));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PlaceDto>> getById(
            @PathVariable Long id, Principal principal) {
        try {
            return ResponseEntity.ok(ApiResponse.ok(placeService.getById(id, getUserId(principal))));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<PlaceDto>> createPlace(@RequestBody Place place) {
        Place created = placeService.create(place);
        return ResponseEntity.ok(ApiResponse.ok(PlaceDto.from(created)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<PlaceDto>> updatePlace(
            @PathVariable Long id, @RequestBody Place place) {
        try {
            Place updated = placeService.update(id, place);
            return ResponseEntity.ok(ApiResponse.ok(PlaceDto.from(updated)));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deletePlace(@PathVariable Long id) {
        placeService.delete(id);
        return ResponseEntity.ok(ApiResponse.ok("Place deleted", null));
    }

    private Long getUserId(Principal principal) {
        if (principal == null) return null;
        return userRepository.findByUsername(principal.getName())
                .map(u -> u.getId()).orElse(null);
    }
}

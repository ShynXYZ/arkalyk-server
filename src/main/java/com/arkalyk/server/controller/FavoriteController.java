package com.arkalyk.server.controller;

import com.arkalyk.server.dto.ApiResponse;
import com.arkalyk.server.dto.PlaceDto;
import com.arkalyk.server.service.FavoriteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/favorites")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<PlaceDto>>> getFavorites(Principal principal) {
        return ResponseEntity.ok(ApiResponse.ok(favoriteService.getUserFavorites(principal.getName())));
    }

    @PostMapping("/{placeId}")
    public ResponseEntity<ApiResponse<Map<String, Boolean>>> toggleFavorite(
            @PathVariable Long placeId, Principal principal) {
        boolean isFav = favoriteService.toggleFavorite(principal.getName(), placeId);
        return ResponseEntity.ok(ApiResponse.ok(
                isFav ? "Added to favorites" : "Removed from favorites",
                Map.of("isFavorite", isFav)
        ));
    }

    @DeleteMapping("/{placeId}")
    public ResponseEntity<ApiResponse<Void>> removeFavorite(
            @PathVariable Long placeId, Principal principal) {
        favoriteService.toggleFavorite(principal.getName(), placeId);
        return ResponseEntity.ok(ApiResponse.ok("Removed from favorites", null));
    }
}

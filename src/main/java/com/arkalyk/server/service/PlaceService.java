package com.arkalyk.server.service;

import com.arkalyk.server.dto.PlaceDto;
import com.arkalyk.server.model.Place;
import com.arkalyk.server.repository.FavoriteRepository;
import com.arkalyk.server.repository.PlaceRepository;
import com.arkalyk.server.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PlaceService {

    private final PlaceRepository placeRepository;
    private final ReviewRepository reviewRepository;
    private final FavoriteRepository favoriteRepository;

    public List<PlaceDto> getAllPlaces(Long userId) {
        return placeRepository.findAll().stream()
                .map(p -> toDto(p, userId))
                .collect(Collectors.toList());
    }

    public PlaceDto getById(Long id, Long userId) {
        Place place = placeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Place not found: " + id));
        return toDto(place, userId);
    }

    public List<PlaceDto> getByCategory(String category, Long userId) {
        Place.Category cat = Place.Category.valueOf(category.toUpperCase());
        return placeRepository.findByCategory(cat).stream()
                .map(p -> toDto(p, userId))
                .collect(Collectors.toList());
    }

    public List<PlaceDto> search(String query, Long userId) {
        return placeRepository.searchPlaces(query).stream()
                .map(p -> toDto(p, userId))
                .collect(Collectors.toList());
    }

    public List<PlaceDto> getTopRated(Long userId) {
        return placeRepository.findTopRated().stream()
                .limit(5)
                .map(p -> toDto(p, userId))
                .collect(Collectors.toList());
    }

    public Place create(Place place) {
        return placeRepository.save(place);
    }

    public Place update(Long id, Place updated) {
        Place place = placeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Place not found: " + id));
        place.setTitle(updated.getTitle());
        place.setDescription(updated.getDescription());
        place.setImageUrl(updated.getImageUrl());
        place.setLatitude(updated.getLatitude());
        place.setLongitude(updated.getLongitude());
        place.setCategory(updated.getCategory());
        return placeRepository.save(place);
    }

    public void delete(Long id) {
        placeRepository.deleteById(id);
    }

    public void updateRating(Long placeId) {
        Double avg = reviewRepository.calculateAverageRating(placeId);
        if (avg != null) {
            Place place = placeRepository.findById(placeId).orElse(null);
            if (place != null) {
                place.setRating(Math.round(avg * 10.0) / 10.0);
                placeRepository.save(place);
            }
        }
    }

    private PlaceDto toDto(Place place, Long userId) {
        PlaceDto dto = PlaceDto.from(place);
        if (userId != null) {
            dto.setFavorite(favoriteRepository.existsByUserIdAndPlaceId(userId, place.getId()));
        }
        return dto;
    }
}

package com.arkalyk.server.dto;

import com.arkalyk.server.model.Place;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PlaceDto {
    private Long id;
    private String title;
    private String description;
    private String imageUrl;
    private Double latitude;
    private Double longitude;
    private String category;
    private Double rating;
    private LocalDateTime createdAt;
    private int reviewCount;
    private boolean isFavorite;

    public static PlaceDto from(Place place) {
        return PlaceDto.builder()
                .id(place.getId())
                .title(place.getTitle())
                .description(place.getDescription())
                .imageUrl(place.getImageUrl())
                .latitude(place.getLatitude())
                .longitude(place.getLongitude())
                .category(place.getCategory() != null ? place.getCategory().name() : null)
                .rating(place.getRating())
                .createdAt(place.getCreatedAt())
                .reviewCount(0)
                .build();
    }
}

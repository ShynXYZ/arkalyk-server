package com.arkalyk.server.dto;

import com.arkalyk.server.model.Review;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ReviewDto {
    private Long id;
    private String username;
    private Long placeId;
    private String comment;
    private Integer stars;
    private LocalDateTime createdAt;

    public static ReviewDto from(Review review) {
        return ReviewDto.builder()
                .id(review.getId())
                .username(review.getUsername())
                .placeId(review.getPlaceId())
                .comment(review.getComment())
                .stars(review.getStars())
                .createdAt(review.getCreatedAt())
                .build();
    }
}

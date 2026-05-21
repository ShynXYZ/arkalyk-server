package com.arkalyk.server.controller;

import com.arkalyk.server.dto.ApiResponse;
import com.arkalyk.server.dto.CreateReviewRequest;
import com.arkalyk.server.dto.ReviewDto;
import com.arkalyk.server.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ReviewDto>>> getReviews(
            @RequestParam Long placeId) {
        return ResponseEntity.ok(ApiResponse.ok(reviewService.getReviewsForPlace(placeId)));
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<ReviewDto>>> getAllReviews() {
        return ResponseEntity.ok(ApiResponse.ok(reviewService.getAllReviews()));
    }

    // No auth required — username comes from the request body
    @PostMapping
    public ResponseEntity<ApiResponse<ReviewDto>> createReview(
            @Valid @RequestBody CreateReviewRequest request) {
        try {
            ReviewDto review = reviewService.createReview(request);
            return ResponseEntity.ok(ApiResponse.ok("Review added", review));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteReview(
            @PathVariable Long id,
            @RequestParam String username) {
        try {
            reviewService.deleteReview(id, username);
            return ResponseEntity.ok(ApiResponse.ok("Review deleted", null));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
}

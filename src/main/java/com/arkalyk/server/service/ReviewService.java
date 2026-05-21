package com.arkalyk.server.service;

import com.arkalyk.server.dto.CreateReviewRequest;
import com.arkalyk.server.dto.ReviewDto;
import com.arkalyk.server.model.Review;
import com.arkalyk.server.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public List<ReviewDto> getReviewsForPlace(Long placeId) {
        return reviewRepository.findByPlaceIdOrderByCreatedAtDesc(placeId)
                .stream().map(ReviewDto::from).collect(Collectors.toList());
    }

    public List<ReviewDto> getAllReviews() {
        return reviewRepository.findAllByOrderByCreatedAtDesc()
                .stream().map(ReviewDto::from).collect(Collectors.toList());
    }

    @Transactional
    public ReviewDto createReview(CreateReviewRequest request) {
        Review review = Review.builder()
                .username(request.getUsername())
                .placeId(request.getPlaceId())
                .comment(request.getComment())
                .stars(request.getStars())
                .build();
        review = reviewRepository.save(review);
        return ReviewDto.from(review);
    }

    @Transactional
    public void deleteReview(Long reviewId, String username) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new IllegalArgumentException("Review not found"));
        if (!review.getUsername().equals(username)) {
            throw new IllegalStateException("Cannot delete another user's review");
        }
        reviewRepository.deleteById(reviewId);
    }
}

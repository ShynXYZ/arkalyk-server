package com.arkalyk.server.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;

@Entity
@Table(name = "reviews")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Store username directly — no server account required to post a review
    @Column(nullable = false)
    private String username;

    // Store placeId directly — places live in the Android Room DB, not the server
    @Column(name = "place_id", nullable = false)
    @NotNull
    private Long placeId;

    @NotBlank
    @Column(columnDefinition = "TEXT")
    private String comment;

    @Min(1) @Max(5)
    private Integer stars;

    @Column(name = "created_at")
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
}

package com.arkalyk.server.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CreateReviewRequest {

    @NotBlank
    private String username;

    @NotNull
    private Long placeId;

    @NotBlank
    private String comment;

    @NotNull
    @Min(1) @Max(5)
    private Integer stars;
}

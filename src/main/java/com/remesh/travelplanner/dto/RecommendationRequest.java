package com.remesh.travelplanner.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record RecommendationRequest(
        @NotBlank String place,
        @NotBlank @Pattern(regexp = "solo|couple|family") String people,
        @NotBlank String date
) {}

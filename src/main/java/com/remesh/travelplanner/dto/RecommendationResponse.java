package com.remesh.travelplanner.dto;

import java.util.List;

public record RecommendationResponse(
        String text,
        List<ItineraryDay> itinerary
) {}

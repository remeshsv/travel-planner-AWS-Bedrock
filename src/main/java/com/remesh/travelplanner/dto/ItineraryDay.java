package com.remesh.travelplanner.dto;

import java.util.List;

public record ItineraryDay(
        int day,
        String date,
        List<Activity> activities
) {}

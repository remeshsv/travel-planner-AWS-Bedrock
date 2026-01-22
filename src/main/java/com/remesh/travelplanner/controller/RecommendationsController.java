package com.remesh.travelplanner.controller;

import com.remesh.travelplanner.dto.RecommendationRequest;
import com.remesh.travelplanner.dto.RecommendationResponse;
import com.remesh.travelplanner.service.RecommendationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class RecommendationsController {

    private final RecommendationService service;

    public RecommendationsController(RecommendationService service) {
        this.service = service;
    }

    @PostMapping("/recommendations")
    public ResponseEntity<RecommendationResponse> recommend(@Valid @RequestBody RecommendationRequest req) {
        RecommendationResponse response = service.generate(req);
        return ResponseEntity.ok(response);
    }
}


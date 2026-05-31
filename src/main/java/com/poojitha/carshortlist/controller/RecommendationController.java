package com.poojitha.carshortlist.controller;

import com.poojitha.carshortlist.model.RecommendationResponse;
import com.poojitha.carshortlist.model.Car;
import com.poojitha.carshortlist.model.UserPreference;
import com.poojitha.carshortlist.service.RecommendationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class RecommendationController {

    private final RecommendationService recommendationService;

    public RecommendationController(
            RecommendationService recommendationService) {

        this.recommendationService = recommendationService;
    }

    @PostMapping("/recommend")
    public List<RecommendationResponse> recommendCars(
            @RequestBody UserPreference preference) {

        return recommendationService
                .recommendCars(preference);
    }
}

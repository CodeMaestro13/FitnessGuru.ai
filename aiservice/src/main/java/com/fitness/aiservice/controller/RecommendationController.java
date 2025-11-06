package com.fitness.aiservice.controller;

import com.fitness.aiservice.model.Recommendation;
import com.fitness.aiservice.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/recommendations")
// step1:- making endpoint that is constructor
public class RecommendationController {

    // now here we need a service for accessing the methods
    private final RecommendationService recommendationService;


    // 1 method-> getUserRecommendation method
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Recommendation>> getUserRecommendations(@PathVariable String userId){

        return ResponseEntity.ok(recommendationService.getUserRecommendation(userId));
    }

    // getActivityRecommendation method

    @GetMapping("/activity/{activityId}")
    public ResponseEntity<Recommendation> getActivityRecommendation(@PathVariable String activityId){

        return ResponseEntity.ok(recommendationService.getActivityRecommendation(activityId));
    }


}

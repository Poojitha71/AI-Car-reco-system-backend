package com.poojitha.carshortlist.service;

import com.poojitha.carshortlist.model.Car;
import com.poojitha.carshortlist.model.RecommendationResponse;
import com.poojitha.carshortlist.model.UserPreference;
import com.poojitha.carshortlist.repository.CarDataLoader;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecommendationService {

    private final CarDataLoader carDataLoader;

    public RecommendationService(CarDataLoader carDataLoader) {
        this.carDataLoader = carDataLoader;
    }

    public List<RecommendationResponse> recommendCars(UserPreference preference) {

        List<Car> cars = carDataLoader.loadCars();

        return cars.stream()
                .map(car -> buildRecommendation(car, preference))
                .sorted(Comparator.comparingInt(RecommendationResponse::getScore)
                        .reversed())
                .limit(3)
                .collect(Collectors.toList());
    }

    private RecommendationResponse buildRecommendation(
            Car car,
            UserPreference preference) {

        int score = calculateScore(car, preference);

        RecommendationResponse response = new RecommendationResponse();

        response.setId(car.getId());
        response.setBrand(car.getBrand());
        response.setModel(car.getModel());
        response.setPrice(car.getPrice());
        response.setFuelType(car.getFuelType());
        response.setTransmission(car.getTransmission());
        response.setSeatingCapacity(car.getSeatingCapacity());
        response.setMileage(car.getMileage());
        response.setSafetyRating(car.getSafetyRating());
        response.setScore(score);

        return response;
    }

    private int calculateScore(
            Car car,
            UserPreference preference) {

        int score = 0;

        // Budget Match = 40
        if (car.getPrice() <= preference.getBudget()) {
            score += 40;
        }

        // Fuel Match = 20
        if (car.getFuelType().equalsIgnoreCase(
                preference.getFuelType())) {
            score += 20;
        }

        // Transmission Match = 10
        if (car.getTransmission().equalsIgnoreCase(
                preference.getTransmission())) {
            score += 10;
        }

        // Seating Match = 10
        if (car.getSeatingCapacity() >=
                preference.getSeatingCapacity()) {
            score += 10;
        }

        // Priority Logic
        String priority = preference.getPriority();

        if ("Mileage".equalsIgnoreCase(priority)) {
            score += (int) car.getMileage();
        }
        else if ("Safety".equalsIgnoreCase(priority)) {
            score += car.getSafetyRating() * 10;
        }
        else if ("Performance".equalsIgnoreCase(priority)) {

            if (car.getPrice() >= 1500000) {
                score += 15;
            } else {
                score += 5;
            }
        }

        return score;
    }
}
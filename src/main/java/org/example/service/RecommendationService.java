package org.example.service;

import org.example.dto.RecommendationResponseDto;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class RecommendationService {

    private final WeatherService weatherService;
    private final ActivityService activityService;

    public RecommendationService(
            WeatherService weatherService,
            ActivityService activityService) {

        this.weatherService = weatherService;
        this.activityService = activityService;
    }

    public Mono<RecommendationResponseDto> getRecommendations(String city) {

        return weatherService.getWeather(city)
                .flatMap(weather ->
                        activityService.getActivities(weather.getWeather())
                                .map(activities ->
                                        new RecommendationResponseDto(
                                                city,
                                                weather.getWeather(),
                                                activities
                                        )
                                )
                );
    }
}
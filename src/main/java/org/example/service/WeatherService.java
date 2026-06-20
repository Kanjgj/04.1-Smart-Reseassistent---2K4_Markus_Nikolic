package org.example.service;

import org.example.dto.OpenMeteoResponseDto;
import org.example.dto.WeatherResponseDto;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class WeatherService {

    private final WebClient webClient = WebClient.create();

    public Mono<WeatherResponseDto> getWeather(String city) {

        return webClient.get()
                .uri("https://api.open-meteo.com/v1/forecast?latitude=55.60&longitude=13.00&current_weather=true")
                .retrieve()
                .bodyToMono(OpenMeteoResponseDto.class)
                .map(response -> {
                    String weather =
                            response.getCurrentWeather().getTemperature() > 15
                                    ? "Sunny"
                                    : "Rainy";

                    return new WeatherResponseDto(weather);
                })
                .onErrorReturn(new WeatherResponseDto("Sunny"));
    }
}
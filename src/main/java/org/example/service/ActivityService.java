package org.example.service;

import org.example.dto.ActivityApiResponseDto;
import org.example.dto.ActivityDto;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class ActivityService {

    private final WebClient webClient = WebClient.create();

    public Mono<List<ActivityDto>> getActivities(String weather) {

        return webClient.get()
                .uri("https://httpbin.org/anything?weather=" + weather)
                .retrieve()
                .bodyToMono(ActivityApiResponseDto.class)
                .map(response -> List.of(
                        new ActivityDto("API activity for " + weather)
                ))
                .onErrorReturn(List.of(
                        new ActivityDto("Visit a museum"),
                        new ActivityDto("Go to a cafe")
                ));
    }
}
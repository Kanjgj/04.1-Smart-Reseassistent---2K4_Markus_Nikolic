package org.example.dto;

import java.util.List;

public class RecommendationResponseDto {

    private String city;
    private String weather;
    private List<ActivityDto> activities;

    public RecommendationResponseDto() {
    }

    public RecommendationResponseDto(String city, String weather, List<ActivityDto> activities) {
        this.city = city;
        this.weather = weather;
        this.activities = activities;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getWeather() {
        return weather;
    }

    public void setWeather(String weather) {
        this.weather = weather;
    }

    public List<ActivityDto> getActivities() {
        return activities;
    }

    public void setActivities(List<ActivityDto> activities) {
        this.activities = activities;
    }
}
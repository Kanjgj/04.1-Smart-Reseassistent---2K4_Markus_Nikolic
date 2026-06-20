package org.example.dto;

public class WeatherResponseDto {

    private String weather;

    public WeatherResponseDto() {
    }

    public WeatherResponseDto(String weather) {
        this.weather = weather;
    }

    public String getWeather() {
        return weather;
    }

    public void setWeather(String weather) {
        this.weather = weather;
    }
}
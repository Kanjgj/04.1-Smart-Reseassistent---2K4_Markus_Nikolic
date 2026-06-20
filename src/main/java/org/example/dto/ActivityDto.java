package org.example.dto;

public class ActivityDto {

    private String name;

    public ActivityDto() {
    }

    public ActivityDto(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
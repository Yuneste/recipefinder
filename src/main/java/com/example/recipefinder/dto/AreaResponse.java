package com.example.recipefinder.dto;

import java.util.List;

public class AreaResponse {

    private List<AreaDto> meals;

    public List<AreaDto> getMeals() {
        return meals;
    }

    public void setMeals(List<AreaDto> meals) {
        this.meals = meals;
    }
}

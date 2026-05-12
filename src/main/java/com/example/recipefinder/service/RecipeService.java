package com.example.recipefinder.service;

import com.example.recipefinder.client.MealDbClient;
import com.example.recipefinder.dto.AreaDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeService {

    private final MealDbClient mealDbClient;

    public RecipeService(MealDbClient mealDbClient) {
        this.mealDbClient = mealDbClient;
    }

    public List<AreaDto> getAreas(){
        return mealDbClient.getAreas().getMeals();
    }

    /**
     * TODO
     * sortieren
     * filtern
     * Fehler behandeln
     * Daten umformen
     * Favoriten speichern
     */
}

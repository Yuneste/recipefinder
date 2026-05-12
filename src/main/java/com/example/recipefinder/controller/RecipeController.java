package com.example.recipefinder.controller;

import com.example.recipefinder.dto.AreaDto;
import com.example.recipefinder.service.RecipeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class RecipeController {

    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @GetMapping("/api/areas")
    public List<AreaDto> getAreas(){
        return recipeService.getAreas();
    }
}

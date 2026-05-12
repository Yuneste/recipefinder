package com.example.recipefinder.client;

import com.example.recipefinder.dto.AreaResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class MealDbClient {

    private final RestClient restClient;

    public MealDbClient() {
        this.restClient = RestClient.builder()
                .baseUrl("https://www.themealdb.com/api/json/v1/1")
                .build();
    }

    public AreaResponse getAreas() {
        return restClient.get()
                .uri("/list.php?a=list")
                .retrieve()
                .body(AreaResponse.class);
    }
}

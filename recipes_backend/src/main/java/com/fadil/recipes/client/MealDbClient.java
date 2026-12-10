package com.fadil.recipes.client;

import com.fadil.recipes.dto.external.MealDbResponseDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class MealDbClient {

    private final RestClient restClient;

    public MealDbClient(RestClient mealDbRestClient){
        this.restClient = mealDbRestClient;
    }

    public MealDbResponseDTO searchByName(String name){

        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/search.php")
                        .queryParam("s", name)
                        .build())
                .retrieve()
                .body(MealDbResponseDTO.class);
    }

    public MealDbResponseDTO filterByIngredient(String ingredient){

        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/filter.php")
                        .queryParam("i", ingredient)
                        .build())
                .retrieve()
                .body(MealDbResponseDTO.class);
    }

    public MealDbResponseDTO lookupById(String id){

        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/lookup.php")
                        .queryParam("i", id)
                        .build())
                .retrieve()
                .body(MealDbResponseDTO.class);
    }
}

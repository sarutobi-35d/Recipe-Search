package com.fadil.recipes.service;

import com.fadil.recipes.client.MealDbClient;
import com.fadil.recipes.dto.RecipeDetailsResponseDTO;
import com.fadil.recipes.dto.RecipeSummaryResponseDTO;
import com.fadil.recipes.dto.external.MealDbResponseDTO;
import com.fadil.recipes.exception.RecipeNotFoundException;
import com.fadil.recipes.mapper.RecipeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecipeService {

    private final MealDbClient mealDbClient;
    private final RecipeMapper recipeMapper;

    public List<RecipeSummaryResponseDTO> searchByName(String name) {

        return recipeMapper.toSummaries(mealDbClient.searchByName(name));
    }

    public List<RecipeSummaryResponseDTO> searchByIngredient(String ingredient) {

        return recipeMapper.toSummaries(mealDbClient.filterByIngredient(ingredient));
    }

    public RecipeDetailsResponseDTO getDetails(String id) {

        MealDbResponseDTO response = mealDbClient.lookupById(id);

        if (response == null || response.getMeals() == null || response.getMeals().isEmpty()) {
            throw new RecipeNotFoundException(id);
        }

        return recipeMapper.toDetails(response.getMeals().get(0));
    }

}

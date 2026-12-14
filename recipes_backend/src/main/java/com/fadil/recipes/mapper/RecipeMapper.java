package com.fadil.recipes.mapper;

import com.fadil.recipes.dto.IngredientResponseDTO;
import com.fadil.recipes.dto.RecipeDetailsResponseDTO;
import com.fadil.recipes.dto.RecipeSummaryResponseDTO;
import com.fadil.recipes.dto.external.MealDbMealDTO;
import com.fadil.recipes.dto.external.MealDbResponseDTO;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class RecipeMapper {

    private static final int MAX_INGREDIENTS = 20;

    public List<RecipeSummaryResponseDTO> toSummaries(MealDbResponseDTO response) {

        if (response == null || response.getMeals() == null) {
            return List.of();
        }
        return response.getMeals().stream()
                .map(this::toSummary)
                .toList();
    }

    public RecipeSummaryResponseDTO toSummary(MealDbMealDTO meal) {

        return new RecipeSummaryResponseDTO(
                meal.getIdMeal(),
                meal.getStrMeal(),
                meal.getStrMealThumb()
        );
    }

    public RecipeDetailsResponseDTO toDetails(MealDbMealDTO meal) {

        return new RecipeDetailsResponseDTO(
                meal.getIdMeal(),
                meal.getStrMeal(),
                meal.getStrMealThumb(),
                meal.getStrInstructions(),
                extractIngredients(meal.getExtraFields())
        );
    }

    private List<IngredientResponseDTO> extractIngredients(Map<String, String> fields) {

        List<IngredientResponseDTO> ingredients = new ArrayList<>();

        for (int i = 1; i <= MAX_INGREDIENTS; i++) {
            String name = fields.get("strIngredient" + i);
            String measure = fields.get("strMeasure" + i);

            if (name == null || name.isBlank()) {
                continue;
            }
            ingredients.add(new IngredientResponseDTO(
                    name.trim(),
                    measure == null ? "" : measure.trim()
            ));
        }
        return ingredients;
    }

}

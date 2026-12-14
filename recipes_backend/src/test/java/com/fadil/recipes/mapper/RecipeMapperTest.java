package com.fadil.recipes.mapper;

import com.fadil.recipes.dto.RecipeDetailsResponseDTO;
import com.fadil.recipes.dto.external.MealDbMealDTO;
import com.fadil.recipes.dto.external.MealDbResponseDTO;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

public class RecipeMapperTest {

    private final RecipeMapper mapper = new RecipeMapper();

    @Test
    void toDetails_shouldIgnoreEmptyIngredients() {

        MealDbMealDTO meal = new MealDbMealDTO();

        meal.setIdMeal("1");
        meal.setStrMeal("Test");
        meal.addExtraFields("strIngredient1", "Salt");
        meal.addExtraFields("strMeasure1", "1 tsp");
        meal.addExtraFields("strIngredient2", "");
        meal.addExtraFields("strMeasure2", " ");
        meal.addExtraFields("strIngredient3", null);

        RecipeDetailsResponseDTO details = mapper.toDetails(meal);

        assertThat(details.getIngredients()).hasSize(1);
        assertThat(details.getIngredients().get(0).getName()).isEqualTo("Salt");
        assertThat(details.getIngredients().get(0).getMeasure()).isEqualTo("1 tsp");
    }

    @Test
    void toSummaries_withNullMeals_shouldReturnEmptyList() {
        MealDbResponseDTO response = new MealDbResponseDTO();

        assertThat(mapper.toSummaries(response)).isEmpty();
    }

}

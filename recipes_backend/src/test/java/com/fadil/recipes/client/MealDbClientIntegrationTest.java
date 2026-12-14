package com.fadil.recipes.client;

import com.fadil.recipes.dto.external.MealDbMealDTO;
import com.fadil.recipes.dto.external.MealDbResponseDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class MealDbClientIntegrationTest {

    @Autowired
    private MealDbClient mealDbClient;

    @Test
    void searchByName_shouldReturnMeals() {

        MealDbResponseDTO response = mealDbClient.searchByName("couscous");

        assertThat(response).isNotNull();
        assertThat(response.getMeals()).isNotNull().isNotEmpty();
        assertThat(response.getMeals().get(0).getIdMeal()).isNotBlank();
    }

    @Test
    void searchByName_withUnknownName_shouldReturnNullMeals() {

        MealDbResponseDTO response = mealDbClient.searchByName("xyzxyz");

        assertThat(response).isNotNull();
        assertThat(response.getMeals()).isNull();
    }

    @Test
    void filterByIngredient_shouldReturnMeals() {

        MealDbResponseDTO response = mealDbClient.filterByIngredient("chicken_breast");

        assertThat(response.getMeals()).isNotNull().isNotEmpty();
    }

    @Test
    void lookupById_shouldReturnFullMealWithExtraFields() {

        MealDbResponseDTO response = mealDbClient.lookupById("52850");

        MealDbMealDTO meal = response.getMeals().get(0);
        assertThat(meal.getStrMeal()).isNotBlank();
        assertThat(meal.getStrInstructions()).isNotBlank();
        assertThat(meal.getExtraFields()).containsKey("strIngredient1");
    }

}

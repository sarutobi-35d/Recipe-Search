package com.fadil.recipes.service;

import com.fadil.recipes.client.MealDbClient;
import com.fadil.recipes.dto.RecipeDetailsResponseDTO;
import com.fadil.recipes.dto.external.MealDbMealDTO;
import com.fadil.recipes.dto.external.MealDbResponseDTO;
import com.fadil.recipes.exception.RecipeNotFoundException;
import com.fadil.recipes.mapper.RecipeMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RecipeServiceTest {

    @Mock
    private MealDbClient mealDbClient;

    @Spy
    private RecipeMapper recipeMapper = new RecipeMapper();

    @InjectMocks
    private RecipeService recipeService;

    @Test
    void getDetails_whenMealsIsNull_shouldThrowNotFound() {

        when(mealDbClient.lookupById("999")).thenReturn(new MealDbResponseDTO());

        assertThatThrownBy(() -> recipeService.getDetails("999"))
                .isInstanceOf(RecipeNotFoundException.class);
    }

    @Test
    void getDetails_whenMealExists_shouldReturnDetails() {

        MealDbMealDTO meal = new MealDbMealDTO();

        meal.setIdMeal("1");
        meal.setStrMeal("Test");
        MealDbResponseDTO response = new MealDbResponseDTO();
        response.setMeals(List.of(meal));
        when(mealDbClient.lookupById("1")).thenReturn(response);

        RecipeDetailsResponseDTO details = recipeService.getDetails("1");

        assertThat(details.getName()).isEqualTo("Test");
    }

}

package com.fadil.recipes.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@AllArgsConstructor
@Getter
public class RecipeDetailsResponseDTO {

    private final String id;
    private final String name;
    private final String imageUrl;
    private final String instructions;
    private final List<IngredientResponseDTO> ingredients;
}

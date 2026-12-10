package com.fadil.recipes.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class IngredientResponseDTO {

    private final String name;
    private final String measure;
}

package com.fadil.recipes.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class IngredientResponse {

    private final String name;
    private final String measure;
}

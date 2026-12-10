package com.fadil.recipes.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class RecipeSummaryResponse {

    private final String id;
    private final String name;
    private final String imageUrl;
}

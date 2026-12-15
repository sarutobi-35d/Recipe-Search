package com.fadil.recipes.controller;

import com.fadil.recipes.dto.RecipeDetailsResponseDTO;
import com.fadil.recipes.dto.RecipeSummaryResponseDTO;
import com.fadil.recipes.service.RecipeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recipes")
@RequiredArgsConstructor
public class RecipeController {

    private final RecipeService recipeService;

    @GetMapping("/search/by-name")
    public List<RecipeSummaryResponseDTO> searchRecipe(@RequestParam String name){

        return recipeService.searchByName(name);
    }

    @GetMapping("/search/by-ingredient")
    public List<RecipeSummaryResponseDTO> searchByIngredient(@RequestParam String ingredient){

        return recipeService.searchByIngredient(ingredient);
    }

    @GetMapping("/{id}")
    public RecipeDetailsResponseDTO getDetails(@PathVariable String id){

        return recipeService.getDetails(id);
    }
}

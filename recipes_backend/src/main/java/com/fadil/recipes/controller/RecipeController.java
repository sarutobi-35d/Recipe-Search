package com.fadil.recipes.controller;

import com.fadil.recipes.dto.RecipeDetailsResponseDTO;
import com.fadil.recipes.dto.RecipeSummaryResponseDTO;
import com.fadil.recipes.service.RecipeService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recipes")
@RequiredArgsConstructor
public class RecipeController {

    private final RecipeService recipeService;

    @GetMapping("/search/by-name")
    public List<RecipeSummaryResponseDTO> searchRecipe(@RequestParam @NotBlank String name){

        return recipeService.searchByName(name);
    }

    @GetMapping("/search/by-ingredient")
    public List<RecipeSummaryResponseDTO> searchByIngredient(@RequestParam @NotBlank String ingredient){

        return recipeService.searchByIngredient(ingredient);
    }

    @GetMapping("/{id}")
    public RecipeDetailsResponseDTO getDetails(@PathVariable @Pattern(regexp = "\\d+") String id){

        return recipeService.getDetails(id);
    }
}

package com.example.garden.controller;

import com.example.garden.model.Recipe;
import com.example.garden.service.RecipeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recipes")
public class RecipeController {

    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @GetMapping
    public List<Recipe> getRecipes(@RequestParam(required = false) String herb) {
        if (herb == null || herb.isEmpty()) {
            return recipeService.getAll();
        }
        return recipeService.getRecipesForHerb(herb);
    }
}

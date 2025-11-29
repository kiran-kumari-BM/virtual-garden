package com.example.garden.service;

import com.example.garden.model.Recipe;
import com.example.garden.repository.RecipeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeService {

    private final RecipeRepository recipeRepository;

    public RecipeService(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    public List<Recipe> getRecipesForHerb(String herbName) {
        return recipeRepository.findByHerbNameIgnoreCase(herbName);
    }

    public List<Recipe> getAll() {
        return recipeRepository.findAll();
    }
}

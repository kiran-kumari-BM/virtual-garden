package com.example.garden.config;

import com.example.garden.model.Recipe;
import com.example.garden.repository.RecipeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RecipeRepository recipeRepository;

    public DataInitializer(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    @Override
    public void run(String... args) {
        // If recipes already exist (from data.sql), do nothing
        if (recipeRepository.count() > 0) {
            return;
        }

        Recipe basilPesto = new Recipe(
                "Classic Basil Pesto",
                "Basil",
                "A fresh and aromatic pesto sauce for pasta or sandwiches.",
                "Blend fresh basil leaves with garlic, pine nuts, parmesan, and olive oil until smooth. Season with salt and pepper."
        );

        Recipe mintTea = new Recipe(
                "Mint Lemon Tea",
                "Mint",
                "A refreshing herbal tea for hot days.",
                "Boil water with fresh mint leaves, add lemon slices and honey to taste. Serve hot or chilled."
        );

        Recipe rosemaryPotatoes = new Recipe(
                "Rosemary Roasted Potatoes",
                "Rosemary",
                "Crispy roasted potatoes with rosemary flavor.",
                "Toss potato cubes with olive oil, salt, pepper, and chopped rosemary. Roast at 200°C until golden."
        );

        Recipe thymeChicken = new Recipe(
                "Lemon Thyme Chicken",
                "Thyme",
                "A bright and fragrant chicken dish.",
                "Marinate chicken with thyme, garlic, lemon, olive oil, salt. Grill until golden."
        );

        Recipe mintMore = new Recipe(
                "Mint Yogurt Raita",
                "Mint",
                "A cool side dish with mint and yogurt.",
                "Mix chopped mint with yogurt, salt, roasted cumin powder and keep chilled."
        );

        recipeRepository.saveAll(Arrays.asList(
                basilPesto,
                mintTea,
                rosemaryPotatoes,
                thymeChicken,
                mintMore
        ));
    }
}

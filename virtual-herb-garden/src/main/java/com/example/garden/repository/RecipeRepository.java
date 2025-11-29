package com.example.garden.repository;

import com.example.garden.model.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {

    List<Recipe> findByHerbNameIgnoreCase(String herbName);
}

package com.example.demo.config;

import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import jakarta.annotation.PostConstruct;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.example.demo.model.Recipe;
import com.example.demo.repository.RecipeRepository;

import java.io.InputStream;
import java.util.*;

@Component
@RequiredArgsConstructor
public class RecipeDL {

    private final RecipeRepository recipeRepository;
    private final ObjectMapper objectMapper;

    @PostConstruct
    public void loadData() {
        try {

            if (recipeRepository.count() > 0) {
                return;
            }

            InputStream inputStream =
                    getClass().getResourceAsStream("/recipes.json");


            Map<String, Recipe> recipeMap =
                    objectMapper.readValue(inputStream,
                            new TypeReference<Map<String, Recipe>>() {});

            List<Recipe> recipes = new ArrayList<>(recipeMap.values());

            for (Recipe recipe : recipes) {

                if (recipe.getPrepTime() != null && recipe.getCookTime() != null) {
                    recipe.setTotalTime(
                            recipe.getPrepTime() + recipe.getCookTime());
                }
            }

            recipeRepository.saveAll(recipes);

            System.out.println("ok load aaiduchu ");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
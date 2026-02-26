package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

import com.example.demo.service.RecipeService;
import com.example.demo.model.Recipe;
import com.example.demo.dto.RecipeDTO;

import java.util.*;

@RestController
@RequiredArgsConstructor
public class RecipeController {

    private final RecipeService recipeService;
    @GetMapping("/gettingall")
    public String gettingallelement(){
        return "Aprm implement pannikalam";
    }

    @PostMapping
    public RecipeDTO createRecipe(@RequestBody Recipe recipe) {
        return recipeService.saveRecipe(recipe);
    }

    @GetMapping("/top-rated")
    public Map<String, List<RecipeDTO>> getTopRecipes(
            @RequestParam(defaultValue = "2") int limit) {

        List<RecipeDTO> topRecipes =
                recipeService.getTopRecipes(limit);

        Map<String, List<RecipeDTO>> response =
                new HashMap<>();

        response.put("data", topRecipes);

        return response;
    }
}
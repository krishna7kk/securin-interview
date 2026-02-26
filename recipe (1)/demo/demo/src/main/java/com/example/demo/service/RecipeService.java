package com.example.demo.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import com.example.demo.repository.RecipeRepository;
import com.example.demo.model.Recipe;
import com.example.demo.dto.RecipeDTO;

import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RecipeService {

    private final RecipeRepository recipeRepository;


    public RecipeDTO saveRecipe(Recipe recipe) {


        if (recipe.getPrepTime() != null && recipe.getCookTime() != null) {
            recipe.setTotalTime(recipe.getPrepTime() + recipe.getCookTime());
        }

        Recipe saved = recipeRepository.save(recipe);

        return mapToDTO(saved);
    }


    public List<RecipeDTO> getTopRecipes(int limit) {

        List<Recipe> recipes =
                recipeRepository.findAllByOrderByRatingDesc(PageRequest.of(0, limit));

        return recipes.stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }


    private RecipeDTO mapToDTO(Recipe recipe) {
        return RecipeDTO.builder()
                .id(recipe.getId())
                .title(recipe.getTitle())
                .cuisine(recipe.getCuisine())
                .rating(recipe.getRating())
                .prep_time(recipe.getPrepTime())
                .cook_time(recipe.getCookTime())
                .total_time(recipe.getTotalTime())
                .description(recipe.getDescription())
                .nutrients(recipe.getNutrients())
                .serves(recipe.getServes())
                .build();
    }

//    public Map<String, List<RecipeDTO>> gettingAllElement() {
//        for (Recipe recipe : recipeRepository.findAll()) {
//
//        }

    //}
}
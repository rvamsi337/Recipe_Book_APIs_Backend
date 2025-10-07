package com.example.recipe;

import com.example.recipe.RecipeRepository;

import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import com.example.recipe.Recipe;
import com.example.recipe.RecipeController;
import java.util.*;

// Don't modify the below code

public class RecipeService implements RecipeRepository {

        private static HashMap<Integer, Recipe> recipeBook = new HashMap<>();

        public RecipeService() {
                recipeBook.put(1,
                                new Recipe(1, "Pasta", "veg",
                                                Arrays.asList("pasta", "tomatoes", "olive oil", "garlic", "basil")));
                recipeBook.put(2, new Recipe(2, "Chicken Curry", "non-veg",
                                Arrays.asList("chicken", "onion", "tomato", "ginger", "garlic", "spices")));
                recipeBook.put(3, new Recipe(3, "Sushi", "non-veg",
                                Arrays.asList("sushi rice", "tuna fish", "seaweed", "wasabi", "ginger")));
                recipeBook.put(4, new Recipe(4, "Mushroom Risotto", "veg",
                                Arrays.asList("rice", "mushrooms", "onion", "garlic", "butter", "parmesan")));
                recipeBook.put(5, new Recipe(5, "Fish and Chips", "non-veg",
                                Arrays.asList("fish", "potatoes", "flour", "oil", "spices")));
        }

        // Don't modify the above code

        // Write your code here
        int recipeId = 6;

        @Override
        public ArrayList<Recipe> recipeBook() {
                ArrayList<Recipe> recipies = new ArrayList<>(recipeBook.values());
                return recipies;
        }

        @Override
        public Recipe addRecipe(Recipe recipe) {
                Recipe newrecipe = recipe;
                if (newrecipe == null) {
                        throw new ResponseStatusException(HttpStatus.NOT_FOUND);
                }
                newrecipe.setRecipeId(recipeId);
                recipeBook.put(recipeId, newrecipe);
                recipeId += 1;
                return newrecipe;
        }

        @Override
        public Recipe requestedRecipe(int recipeId) {
                Recipe reqRecipe = recipeBook.get(recipeId);
                if (reqRecipe == null) {
                        throw new ResponseStatusException(HttpStatus.NOT_FOUND);
                }
                return reqRecipe;
        }

        @Override
        public Recipe updateRecipe(int recipeId, Recipe recipe) {
                Recipe existingRecipe = recipeBook.get(recipeId);
                if (existingRecipe == null) {
                        throw new ResponseStatusException(HttpStatus.NOT_FOUND);
                } else {
                        if (recipe.getRecipeName() != null) {
                                existingRecipe.setRecipeName(recipe.getRecipeName());
                        }
                        if (recipe.getRecipeType() != null) {
                                existingRecipe.setRecipeType(recipe.getRecipeType());
                        }
                        if (recipe.getIngredients() != null) {
                                existingRecipe.setIngredients(recipe.getIngredients());
                        }
                }
                return existingRecipe;
        }

        @Override
        public void deleteRecipe(int recipeId){
                if(recipeBook.get(recipeId)==null){
                         throw new ResponseStatusException(HttpStatus.NOT_FOUND);
                }else{
                        recipeBook.remove(recipeId);
                        throw new ResponseStatusException(HttpStatus.NO_CONTENT);
                }
                
        }
}
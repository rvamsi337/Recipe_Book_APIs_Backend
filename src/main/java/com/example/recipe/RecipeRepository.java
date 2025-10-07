// Write your code here
package com.example.recipe;

import java.util.*;
import com.example.recipe.Recipe;
//import com.example.recipe.RecipeController;

public interface RecipeRepository {

    ArrayList<Recipe> recipeBook();

    Recipe addRecipe(Recipe recipe);

    Recipe requestedRecipe(int recipeId);

    Recipe updateRecipe(int recipeId, Recipe recipe);

    void deleteRecipe(int recipeId);
}
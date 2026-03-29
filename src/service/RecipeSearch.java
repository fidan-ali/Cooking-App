package service;

import model.Recipe;

import java.util.ArrayList;
import java.util.List;

public class RecipeSearch {
    private List<Recipe> recipes;
    public RecipeSearch(){
        recipes = new ArrayList<>();
    }
    public void addRecipe(Recipe recipe){
        recipes.add(recipe);
    }

    public List<Recipe> searchByName(String name){
        List<Recipe> result = new ArrayList<>();

        for(Recipe recipe : recipes){
            if(recipe.getName().toLowerCase().contains(name.toLowerCase())){
                result.add(recipe);
            }
        }
        return result;
    }
    public List<Recipe> searchByIngredient(String ingredient){
        List<Recipe> result = new ArrayList<>();
        for(Recipe recipe : recipes){
            for(String ing : recipe.getIngredients()) {
                if(ing.toLowerCase().contains(ing.toLowerCase())){
                    result.add(recipe);
                    break;
                }
            }
        }
        return result;
    }
}

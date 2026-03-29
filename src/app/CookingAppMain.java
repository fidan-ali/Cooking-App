package app;

import model.*;
import service.RecipeSearch;

import java.util.Arrays;
import java.util.List;

public class CookingAppMain {
    public static void main(String[] args){
        RecipeSearch recipeSearch = new RecipeSearch();

        Recipe vegRecipe = new VegetarianRecipe(
                "Vegetable Pasta",
                Arrays.asList("Pasta", "Tomato", "Onion", "Garlic"),
                "Boil pasta and mix with vegetables."
        );

        Recipe nonVegRecipe = new NonVegetarianRecipe(
                "Chicken Curry",
                Arrays.asList("Chicken", "Onion", "Spices", "Garlic"),
                "Cook chicken with spices."
        );

        Recipe bakingRecipe = new BakingRecipe(
                "Chocolate Cake",
                Arrays.asList("Flour", "Sugar", "Cocoa", "Eggs"),
                "Mix ingredients and bake.",
                180,
                45
        );

        recipeSearch.addRecipe(vegRecipe);
        recipeSearch.addRecipe(nonVegRecipe);
        recipeSearch.addRecipe(bakingRecipe);

        System.out.println("Search by Name: ");
        List<Recipe> nameResults = recipeSearch.searchByName("cake");

        for (Recipe r : nameResults) {
            System.out.println(r.getName());
        }

        System.out.println("\nSearch by Ingredient:");
        List<Recipe> ingredientResults = recipeSearch.searchByIngredient("Onion");

        for (Recipe r : ingredientResults) {
            System.out.println(r.getName());
        }

        // Polymorphism example
        System.out.println("\nCooking Time:");

        if (bakingRecipe instanceof BakingRecipe) {
            BakingRecipe br = (BakingRecipe) bakingRecipe;
            System.out.println(br.getName() + " cooking time: " + br.get_cooking_time() + " minutes");
        }
    }
}

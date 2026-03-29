package model;

import interfaces.CookingMethod;

import java.util.List;

public class BakingRecipe extends Recipe implements CookingMethod {
    private float oven_temp;
    private float bake_time;

    public BakingRecipe(String name, List<String> ingredients, String instructions, float oven_temp, float bake_time) {
        super(name, ingredients, instructions);
        this.oven_temp = oven_temp;
        this.bake_time = bake_time;
    }

    public float getOven_temp() {
        return oven_temp;
    }

    public float getBake_time() {
        return bake_time;
    }

    public void setBake_time(float bake_time) {
        this.bake_time = bake_time;
    }

    public void setOven_temp(float oven_temp) {
        this.oven_temp = oven_temp;
    }

    @Override
    public double get_cooking_time(){
        return bake_time;
    }


}

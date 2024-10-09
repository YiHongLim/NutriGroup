package com.example.loginscreen;

public class FoodItemObject {
    private String name;
    private int cals;
    private int protein;
    private int carbs;
    private int fat;
    private int servings;


    // creates a new FoodItemObject, used in the adapter
    public FoodItemObject (String name, int cals, int protein, int carbs, int fat, int servings){
        this.name = name;
        this.cals = cals;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
        this.servings = servings;
    }


    // methods to return each value when creating an object
    public String getName() { return name; }

    public int getCals() { return cals; }

    public int getProtein() { return protein; }

    public int getCarbs() { return carbs; }

    public int getFat() { return fat; }

    public int getServings() { return servings; }
}

package com.example.loginscreen;

public class FoodItemObject {
    private String name, cals, protein, carbs, fat, servings;




    // creates a new FoodItemObject, used in the adapter
    public FoodItemObject (String name, String cals, String protein, String carbs, String fat, String servings){
        this.name = name;
        this.cals = cals;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
        this.servings = servings;
    }


    // methods to return each value when creating an object
    public String getName() { return name; }

    public String getCals() { return cals; }

    public String getProtein() { return protein; }

    public String getCarbs() { return carbs; }

    public String getFat() { return fat; }

    public String getServings(){ return servings; }

    public  void updateName(String newName) { name = newName; }

    public  void updateCals(String newCals) { cals = newCals; }

    public  void updateProtein(String newProtein) { protein = newProtein; }

    public  void updateCarbs(String newCarbs) { carbs = newCarbs; }

    public  void updateFat(String newFat) { fat = newFat; }

    public void updateServings(String newServings) { servings = newServings; }

}

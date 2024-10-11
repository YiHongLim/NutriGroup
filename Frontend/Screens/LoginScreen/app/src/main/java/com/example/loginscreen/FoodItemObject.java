package com.example.loginscreen;

public class FoodItemObject {
    private String name;
    private double cals, protein, carbs, fat;
    private int servings, id;




    // creates a new FoodItemObject, used in the adapter
    public FoodItemObject (int id, String name, double cals, double protein, double carbs, double fat, int servings){
        this.id = id;
        this.name = name;
        this.cals = cals;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
        this.servings = servings;
    }


    // methods to return each value when creating an object
    public String getName() { return name; }

    public double getCals() { return getServings() * cals; }

    public double getProtein() { return getServings() *protein; }

    public double getCarbs() { return getServings() * carbs; }

    public double getFat() { return getServings() *fat; }

    public int getServings(){ return servings; }

    public int getId() { return id; }

    public  void updateName(String newName) { name = newName; }

    public  void updateCals(double newCals) { cals = newCals; }

    public  void updateProtein(double newProtein) { protein = newProtein; }

    public  void updateCarbs(double newCarbs) { carbs = newCarbs; }

    public  void updateFat(double newFat) { fat = newFat; }

    public void updateServings(int newServings) { servings = newServings; }

    public void updateId(int newId) { id = newId; }

}

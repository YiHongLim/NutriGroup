package com.example.loginscreen;

public class SingleGroupObject {
    private String username;
    private int totalCalories;
    private int totalProtein;
    private int totalCarbs;
    private int totalFat;

    public SingleGroupObject(String username){ //int totalCalories, int totalProtein, int totalCarbs, int totalFat) {
        this.username = username;
//        this.totalCalories = totalCalories;
//        this.totalProtein = totalProtein;
//        this.totalCarbs = totalCarbs;
//        this.totalFat = totalFat;
    }

    // Getters (and setters if necessary)
    public String getUsername() {
        return username;
    }

//    public int getTotalCalories() {
//        return totalCalories;
//    }
//
//    public int getTotalProtein() {
//        return totalProtein;
//    }
//
//    public int getTotalCarbs() {
//        return totalCarbs;
//    }
//
//    public int getTotalFat() {
//        return totalFat;
//    }
}

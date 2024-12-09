package com.example.loginscreen;

public class WeightliftObject {
    private String weightName;
    private int sets, reps, weight;


    public WeightliftObject(String weightName, int sets, int reps, int weight) {
        this.weightName = weightName;
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
    }

    public String getWeightName() { return weightName; }

    public int getSets() { return sets; }

    public int getReps() { return reps; }

    public int getWeight() { return weight; }


}

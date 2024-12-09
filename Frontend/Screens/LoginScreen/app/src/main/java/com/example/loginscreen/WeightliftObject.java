package com.example.loginscreen;

public class WeightliftObject {
    private String weightName;
    private int sets, reps, weight;
    private long id;


    public WeightliftObject(String weightName, int sets, int reps, int weight, long id) {
        this.weightName = weightName;
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
        this.id = id;
    }

    public String getWeightName() { return weightName; }

    public int getSets() { return sets; }

    public int getReps() { return reps; }

    public int getWeight() { return weight; }

    public long getWeightId() { return id; }


}

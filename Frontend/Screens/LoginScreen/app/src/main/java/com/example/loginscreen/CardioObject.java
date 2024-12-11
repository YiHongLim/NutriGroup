package com.example.loginscreen;

public class CardioObject {

    private String cardioName;
    private int duration, intesnity, calories;
    private long id;

    public CardioObject(String cardioName, int duration, int intesnity, long id, int calories) {
        this.cardioName = cardioName;
        this.duration = duration;
        this.intesnity = intesnity;
        this.calories = calories;
        this.id = id;
    }

    public String getCardioName() { return cardioName; }

    public int getDuration() { return duration; }

    public int getIntesnity() { return intesnity; }

    public long getCardioId() { return id; }

    public int getCalories() { return duration * intesnity; }


}

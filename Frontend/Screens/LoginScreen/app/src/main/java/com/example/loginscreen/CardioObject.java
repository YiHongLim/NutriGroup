package com.example.loginscreen;

public class CardioObject {

    private String cardioName;
    private int duration, intesnity;
    private long id;
    public CardioObject(String cardioName, int duration, int intesnity, long id) {
        this.cardioName = cardioName;
        this.duration = duration;
        this.intesnity = intesnity;
    }

    public String getCardioName() { return cardioName; }

    public int getDuration() { return duration; }

    public int getIntesnity() { return intesnity; }

    public long getCardioId() { return id; }

}

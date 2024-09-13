package coms309.calorie;


public class Calorie {

    private Long id;
    private String foodItem;
    private int calories;

    public Calorie() {

    }

    public Calorie(Long id, String foodItem, int calories) {
        this.id = id;
        this.foodItem = foodItem;
        this.calories = calories;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFoodItem() {
        return this.foodItem;
    }

    public void setFoodItem(String foodItem) {
        this.foodItem = foodItem;
    }

    public int getCalories() {
        return this.calories;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

}

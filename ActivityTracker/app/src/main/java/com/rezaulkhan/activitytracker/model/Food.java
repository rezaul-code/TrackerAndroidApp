package com.rezaulkhan.activitytracker.model;

public class Food {
    private String name;
    private int caloriesPer100g;

    public Food(String name, int caloriesPer100g) {
        this.name = name;
        this.caloriesPer100g = caloriesPer100g;
    }

    public String getName() {
        return name;
    }

    public int getCaloriesPer100g() {
        return caloriesPer100g;
    }

    // Important for showing the name in a Spinner
    @Override
    public String toString() {
        return name;
    }
}
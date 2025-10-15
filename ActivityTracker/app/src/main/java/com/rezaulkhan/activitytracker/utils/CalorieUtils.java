package com.rezaulkhan.activitytracker.utils;

public class CalorieUtils {
    public static double calculateFoodCalories(int caloriesPer100g, int quantity) {
        return (caloriesPer100g / 100.0) * quantity;
    }

    public static double calculateActivityCalories(double caloriesPerMinute, int duration) {
        return caloriesPerMinute * duration;
    }
}
// File: com/rezaulkhan/activitytracker/model/DailySummary.java
package com.rezaulkhan.activitytracker.model;

public class DailySummary {
    private String date;
    private double totalCaloriesConsumed;
    private double totalCaloriesBurned;

    public DailySummary(String date, double totalCaloriesConsumed, double totalCaloriesBurned) {
        this.date = date;
        this.totalCaloriesConsumed = totalCaloriesConsumed;
        this.totalCaloriesBurned = totalCaloriesBurned;
    }

    public String getDate() {
        return date;
    }

    public double getTotalCaloriesConsumed() {
        return totalCaloriesConsumed;
    }

    public double getTotalCaloriesBurned() {
        return totalCaloriesBurned;
    }
}
package com.rezaulkhan.activitytracker.model;

public class ActivityItem {
    private String name;
    private double caloriesPerMinute;

    public ActivityItem(String name, double caloriesPerMinute) {
        this.name = name;
        this.caloriesPerMinute = caloriesPerMinute;
    }

    public String getName() {
        return name;
    }

    public double getCaloriesPerMinute() {
        return caloriesPerMinute;
    }

    @Override
    public String toString() {
        return name;
    }
}
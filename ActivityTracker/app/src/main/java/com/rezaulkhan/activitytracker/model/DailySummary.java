package com.rezaulkhan.activitytracker.model;

public class DailySummary {
    private String date;
    private double caloriesConsumed;
    private double caloriesBurned;
    private double netBalance;

    public DailySummary(String date, double caloriesConsumed, double caloriesBurned) {
        this.date = date;
        this.caloriesConsumed = caloriesConsumed;
        this.caloriesBurned = caloriesBurned;
        this.netBalance = caloriesConsumed - caloriesBurned;
    }

    public String getDate() {
        return date;
    }

    public double getCaloriesConsumed() {
        return caloriesConsumed;
    }

    public double getCaloriesBurned() {
        return caloriesBurned;
    }

    public double getNetBalance() {
        return netBalance;
    }

    public String getFormattedDate() {
        // Format date to more readable format
        try {
            String[] parts = date.split("-");
            String[] months = {"", "Jan", "Feb", "Mar", "Apr", "May", "Jun",
                    "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
            int month = Integer.parseInt(parts[1]);
            return parts[2] + " " + months[month] + " " + parts[0];
        } catch (Exception e) {
            return date;
        }
    }
}
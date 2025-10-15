package com.rezaulkhan.activitytracker.data;

import com.rezaulkhan.activitytracker.model.ActivityItem;
import java.util.Arrays;
import java.util.List;

public class ActivityData {
    // Note: Values are approximate calories burned per minute for an average-weight person.
    public static final List<ActivityItem> ACTIVITIES = Arrays.asList(

            // --- WALKING & RUNNING ---
            new ActivityItem("Walking (leisurely, slow pace)", 2.5),
            new ActivityItem("Walking (moderate pace, 3 mph)", 3.5),
            new ActivityItem("Walking (brisk pace, 4 mph)", 5.0),
            new ActivityItem("Walking (uphill)", 6.5),
            new ActivityItem("Treadmill (walking)", 4.0),
            new ActivityItem("Jogging (light)", 7.0),
            new ActivityItem("Running (5 mph / 12 min/mile)", 8.0),
            new ActivityItem("Running (6 mph / 10 min/mile)", 10.0),
            new ActivityItem("Running (7.5 mph / 8 min/mile)", 12.5),
            new ActivityItem("Running (sprints)", 15.0),
            new ActivityItem("Stair climbing", 9.0),

            // --- GYM & FITNESS ---
            new ActivityItem("Weight Training (general)", 4.0),
            new ActivityItem("Weight Training (vigorous)", 6.0),
            new ActivityItem("Circuit Training", 8.0),
            new ActivityItem("Bodyweight Exercises (e.g., pushups, situps)", 7.0),
            new ActivityItem("Aerobics (low impact)", 5.0),
            new ActivityItem("Aerobics (high impact)", 7.0),
            new ActivityItem("Yoga (Hatha)", 2.5),
            new ActivityItem("Yoga (Power/Vinyasa)", 4.0),
            new ActivityItem("Pilates", 3.5),
            new ActivityItem("Stretching (mild)", 2.0),
            new ActivityItem("Elliptical Trainer", 9.0),
            new ActivityItem("Rowing Machine (moderate)", 7.0),
            new ActivityItem("Rowing Machine (vigorous)", 12.0),
            new ActivityItem("Stationary Bike (moderate)", 7.0),
            new ActivityItem("Stationary Bike (vigorous)", 10.5),
            new ActivityItem("Spinning Class", 9.0),
            new ActivityItem("Jump Rope / Skipping", 11.0),
            new ActivityItem("Boxing (punching bag)", 6.0),
            new ActivityItem("Calisthenics", 8.0),
            new ActivityItem("Zumba / Dance Fitness", 7.5),

            // --- SPORTS ---
            new ActivityItem("Badminton (casual)", 4.5),
            new ActivityItem("Badminton (competitive)", 7.0),
            new ActivityItem("Basketball (shooting baskets)", 4.5),
            new ActivityItem("Basketball (game)", 8.0),
            new ActivityItem("Cricket (batting, bowling)", 5.0),
            new ActivityItem("Cricket (fielding)", 4.0),
            new ActivityItem("Football / Soccer (casual)", 7.0),
            new ActivityItem("Football / Soccer (competitive)", 10.0),
            new ActivityItem("Tennis (singles)", 8.0),
            new ActivityItem("Tennis (doubles)", 6.0),
            new ActivityItem("Volleyball (casual)", 3.0),
            new ActivityItem("Volleyball (competitive)", 8.0),
            new ActivityItem("Table Tennis", 4.0),
            new ActivityItem("Golf (walking, carrying clubs)", 4.5),
            new ActivityItem("Martial Arts (e.g., Karate, Judo)", 10.0),
            new ActivityItem("Boxing (sparring)", 9.0),

            // --- OUTDOOR & RECREATIONAL ACTIVITIES ---
            new ActivityItem("Cycling (leisurely, <10 mph)", 4.0),
            new ActivityItem("Cycling (moderate, 12-14 mph)", 8.0),
            new ActivityItem("Cycling (vigorous, >16 mph)", 12.0),
            new ActivityItem("Hiking (cross-country)", 6.0),
            new ActivityItem("Rock Climbing", 11.0),
            new ActivityItem("Kayaking / Canoeing", 5.0),
            new ActivityItem("Frisbee", 3.0),
            new ActivityItem("Skateboarding", 5.0),
            new ActivityItem("Rollerblading", 7.0),
            new ActivityItem("Dancing (social)", 4.5),
            new ActivityItem("Horseback Riding", 4.0),

            // --- WATER ACTIVITIES ---
            new ActivityItem("Swimming (leisurely)", 6.0),
            new ActivityItem("Swimming (freestyle, moderate)", 8.0),
            new ActivityItem("Swimming (breaststroke)", 10.0),
            new ActivityItem("Swimming (butterfly)", 11.0),
            new ActivityItem("Water Aerobics", 4.0),

            // --- HOME & DAILY CHORES ---
            new ActivityItem("Cleaning (light, dusting)", 2.5),
            new ActivityItem("Cleaning (moderate, vacuuming, mopping)", 3.5),
            new ActivityItem("Cleaning (heavy, scrubbing floors)", 4.5),
            new ActivityItem("Cooking / Food Preparation", 3.0),
            new ActivityItem("Washing Dishes", 2.2),
            new ActivityItem("Gardening (general)", 4.0),
            new ActivityItem("Mowing the Lawn", 5.5),
            new ActivityItem("Shopping (walking with cart)", 2.5),
            new ActivityItem("Carrying Groceries Upstairs", 7.5),
            new ActivityItem("Playing with Kids (moderate)", 4.0),
            new ActivityItem("Moving Furniture", 6.0),
            new ActivityItem("Washing Car", 3.0),

            // --- SEDENTARY & LOW INTENSITY ---
            new ActivityItem("Sitting (office work, studying)", 1.5),
            new ActivityItem("Standing", 1.8),
            new ActivityItem("Reading (sitting)", 1.3),
            new ActivityItem("Watching TV", 1.0),
            new ActivityItem("Driving a car", 2.0),
            new ActivityItem("Praying (Namaz/Salah)", 1.5),
            new ActivityItem("Meditation", 1.0),
            new ActivityItem("Sleeping", 0.9)
    );
}
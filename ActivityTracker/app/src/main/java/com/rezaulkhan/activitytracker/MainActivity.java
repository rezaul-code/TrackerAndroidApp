package com.rezaulkhan.activitytracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.rezaulkhan.activitytracker.database.TrackerDatabase;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private TextView tvCaloriesConsumed, tvCaloriesBurned, tvNetBalance;
    private TrackerDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new TrackerDatabase(this);

        tvCaloriesConsumed = findViewById(R.id.tvCaloriesConsumed);
        tvCaloriesBurned = findViewById(R.id.tvCaloriesBurned);
        tvNetBalance = findViewById(R.id.tvNetBalance);

        Button btnAddFood = findViewById(R.id.btnAddFood);
        Button btnAddActivity = findViewById(R.id.btnAddActivity);
        Button btnViewSummary = findViewById(R.id.btnViewSummary);

        btnAddFood.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddFoodActivity.class));
        });

        btnAddActivity.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddActivityActivity.class));
        });

        btnViewSummary.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SummaryActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateDashboard();
    }

    private void updateDashboard() {
        double consumed = db.getTodaysCaloriesConsumed();
        double burned = db.getTodaysCaloriesBurned();
        double net = consumed - burned;

        tvCaloriesConsumed.setText("Intake: " + String.format("%.0f", consumed) + " kcal");
        tvCaloriesBurned.setText("Burned: " + String.format("%.0f", burned) + " kcal");
        tvNetBalance.setText("Net: " + String.format("%.0f", net) + " kcal");
    }
}
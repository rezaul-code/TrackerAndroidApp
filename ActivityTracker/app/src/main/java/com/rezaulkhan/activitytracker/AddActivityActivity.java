package com.rezaulkhan.activitytracker;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.rezaulkhan.activitytracker.data.ActivityData;
import com.rezaulkhan.activitytracker.database.TrackerDatabase;
import com.rezaulkhan.activitytracker.model.ActivityItem;
import com.rezaulkhan.activitytracker.utils.CalorieUtils;
import com.rezaulkhan.activitytracker.utils.DateUtils;

public class AddActivityActivity extends AppCompatActivity {

    private Spinner activitySpinner;
    private EditText etDuration;
    private Button btnSaveActivity;
    private TrackerDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_activity);

        db = new TrackerDatabase(this);

        activitySpinner = findViewById(R.id.spinner_activity);
        etDuration = findViewById(R.id.et_duration);
        btnSaveActivity = findViewById(R.id.btn_save_activity);

        // Populate the spinner
        ArrayAdapter<ActivityItem> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, ActivityData.ACTIVITIES);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        activitySpinner.setAdapter(adapter);

        // Save button logic
        btnSaveActivity.setOnClickListener(v -> {
            String durationText = etDuration.getText().toString().trim();

            if (durationText.isEmpty()) {
                Toast.makeText(this, "Please enter duration", Toast.LENGTH_SHORT).show();
                return;
            }

            ActivityItem selectedActivity = (ActivityItem) activitySpinner.getSelectedItem();
            int duration = Integer.parseInt(durationText);

            double totalCaloriesBurned = CalorieUtils.calculateActivityCalories(selectedActivity.getCaloriesPerMinute(), duration);

            db.addActivityLog(selectedActivity.getName(), duration, totalCaloriesBurned, DateUtils.getToday());

            Toast.makeText(this, "Activity logged successfully!", Toast.LENGTH_SHORT).show();
            finish(); // Go back to MainActivity
        });
    }
}
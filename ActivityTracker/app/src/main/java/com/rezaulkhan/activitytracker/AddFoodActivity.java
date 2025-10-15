package com.rezaulkhan.activitytracker;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.rezaulkhan.activitytracker.data.FoodData;
import com.rezaulkhan.activitytracker.database.TrackerDatabase;
import com.rezaulkhan.activitytracker.model.Food;
import com.rezaulkhan.activitytracker.utils.CalorieUtils;
import com.rezaulkhan.activitytracker.utils.DateUtils;

public class AddFoodActivity extends AppCompatActivity {

    private Spinner foodSpinner;
    private EditText etQuantity;
    private Button btnSaveFood;
    private TrackerDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_food);

        db = new TrackerDatabase(this);

        foodSpinner = findViewById(R.id.spinner_food);
        etQuantity = findViewById(R.id.et_quantity);
        btnSaveFood = findViewById(R.id.btn_save_food);

        // Populate the spinner
        ArrayAdapter<Food> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, FoodData.FOODS);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        foodSpinner.setAdapter(adapter);

        // Save button logic
        btnSaveFood.setOnClickListener(v -> {
            String quantityText = etQuantity.getText().toString().trim();

            if (quantityText.isEmpty()) {
                Toast.makeText(this, "Please enter quantity", Toast.LENGTH_SHORT).show();
                return;
            }

            Food selectedFood = (Food) foodSpinner.getSelectedItem();
            int quantity = Integer.parseInt(quantityText);

            double totalCalories = CalorieUtils.calculateFoodCalories(selectedFood.getCaloriesPer100g(), quantity);

            db.addFoodLog(selectedFood.getName(), quantity, totalCalories, DateUtils.getToday());

            Toast.makeText(this, "Food logged successfully!", Toast.LENGTH_SHORT).show();
            finish(); // Go back to MainActivity
        });
    }
}
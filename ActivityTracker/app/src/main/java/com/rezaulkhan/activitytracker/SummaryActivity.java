// File: com/rezaulkhan/activitytracker/SummaryActivity.java
package com.rezaulkhan.activitytracker;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.rezaulkhan.activitytracker.database.TrackerDatabase;
import com.rezaulkhan.activitytracker.model.DailySummary;
import java.util.List;

public class SummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        TrackerDatabase db = new TrackerDatabase(this);
        RecyclerView recyclerView = findViewById(R.id.recyclerViewSummary);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<DailySummary> summaryList = db.getAllDailySummaries();

        SummaryAdapter adapter = new SummaryAdapter(summaryList);
        recyclerView.setAdapter(adapter);
    }
}
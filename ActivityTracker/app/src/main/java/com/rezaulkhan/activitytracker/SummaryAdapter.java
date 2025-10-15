// File: com/rezaulkhan/activitytracker/SummaryAdapter.java
package com.rezaulkhan.activitytracker;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.rezaulkhan.activitytracker.model.DailySummary;
import java.util.List;

public class SummaryAdapter extends RecyclerView.Adapter<SummaryAdapter.SummaryViewHolder> {

    private List<DailySummary> summaryList;

    public SummaryAdapter(List<DailySummary> summaryList) {
        this.summaryList = summaryList;
    }

    @NonNull
    @Override
    public SummaryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_summary_day, parent, false);
        return new SummaryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SummaryViewHolder holder, int position) {
        DailySummary summary = summaryList.get(position);
        holder.bind(summary);
    }

    @Override
    public int getItemCount() {
        return summaryList.size();
    }

    static class SummaryViewHolder extends RecyclerView.ViewHolder {
        TextView tvDate, tvConsumed, tvBurned, tvNetBalance;

        public SummaryViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvConsumed = itemView.findViewById(R.id.tvConsumed);
            tvBurned = itemView.findViewById(R.id.tvBurned);
            tvNetBalance = itemView.findViewById(R.id.tvNetBalance);
        }

        public void bind(DailySummary summary) {
            double net = summary.getTotalCaloriesConsumed() - summary.getTotalCaloriesBurned();

            tvDate.setText(summary.getDate());
            tvConsumed.setText(String.format("Consumed: %.0f kcal", summary.getTotalCaloriesConsumed()));
            tvBurned.setText(String.format("Burned: %.0f kcal", summary.getTotalCaloriesBurned()));
            tvNetBalance.setText(String.format("Net: %+.0f kcal", net));

            if (net >= 0) {
                tvNetBalance.setTextColor(Color.parseColor("#4CAF50")); // Green
            } else {
                tvNetBalance.setTextColor(Color.parseColor("#F44336")); // Red
            }
        }
    }
}
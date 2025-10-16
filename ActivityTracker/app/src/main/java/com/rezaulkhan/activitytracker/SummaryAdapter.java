package com.rezaulkhan.activitytracker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.rezaulkhan.activitytracker.model.DailySummary;
import java.util.List;

public class SummaryAdapter extends RecyclerView.Adapter<SummaryAdapter.SummaryViewHolder> {

    private List<DailySummary> summaries;

    public SummaryAdapter(List<DailySummary> summaries) {
        this.summaries = summaries;
    }

    @NonNull
    @Override
    public SummaryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_summary_day, parent, false);
        return new SummaryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SummaryViewHolder holder, int position) {
        DailySummary summary = summaries.get(position);
        holder.bind(summary);
    }

    @Override
    public int getItemCount() {
        return summaries.size();
    }

    static class SummaryViewHolder extends RecyclerView.ViewHolder {
        private TextView tvDate, tvConsumed, tvBurned, tvNet;

        public SummaryViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvConsumed = itemView.findViewById(R.id.tvConsumed);
            tvBurned = itemView.findViewById(R.id.tvBurned);
            tvNet = itemView.findViewById(R.id.tvNet);
        }

        public void bind(DailySummary summary) {
            tvDate.setText(summary.getFormattedDate());
            tvConsumed.setText(String.format("%.0f kcal", summary.getCaloriesConsumed()));
            tvBurned.setText(String.format("%.0f kcal", summary.getCaloriesBurned()));

            double net = summary.getNetBalance();
            tvNet.setText(String.format("%.0f kcal", net));

            // Change color based on net balance
            if (net > 0) {
                tvNet.setTextColor(0xFF4CAF50); // Green for positive
            } else if (net < 0) {
                tvNet.setTextColor(0xFFFF5722); // Red for negative
            } else {
                tvNet.setTextColor(0xFF2196F3); // Blue for zero
            }
        }
    }
}
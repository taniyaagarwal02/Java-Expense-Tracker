package com.example.javaexpensetracker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;
import com.google.android.material.progressindicator.LinearProgressIndicator;

import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.ViewHolder> {

    private List<CategoryBreakdown> categories;

    public CategoryAdapter(List<CategoryBreakdown> categories) {
        this.categories = categories;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_category_breakdown, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CategoryBreakdown category = categories.get(position);
        holder.name.setText(category.getCategory());
        holder.amount.setText(category.getAmount());
        holder.progress.setProgress(category.getProgress());
        holder.icon.setImageResource(category.getIconRes());
        holder.iconCard.setCardBackgroundColor(category.getColor() & 0x1AFFFFFF | 0x1A000000); // Light version of color
        holder.icon.setColorFilter(category.getColor());
        holder.progress.setIndicatorColor(category.getColor());
        holder.progressText.setText(category.getProgress() + "% of total");
    }

    @Override
    public int getItemCount() {
        return categories.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, amount, progressText;
        ImageView icon;
        LinearProgressIndicator progress;
        MaterialCardView iconCard;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.tv_category_name);
            amount = itemView.findViewById(R.id.tv_category_amount);
            progressText = itemView.findViewById(R.id.tv_progress_text);
            icon = itemView.findViewById(R.id.iv_category_icon);
            progress = itemView.findViewById(R.id.progress_indicator);
            iconCard = itemView.findViewById(R.id.icon_card);
        }
    }
}
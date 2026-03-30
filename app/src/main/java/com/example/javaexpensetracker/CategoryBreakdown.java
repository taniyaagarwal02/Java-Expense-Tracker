package com.example.javaexpensetracker;

public class CategoryBreakdown {
    private String category;
    private String amount;
    private int progress;
    private int iconRes;
    private int color;

    public CategoryBreakdown(String category, String amount, int progress, int iconRes, int color) {
        this.category = category;
        this.amount = amount;
        this.progress = progress;
        this.iconRes = iconRes;
        this.color = color;
    }

    public String getCategory() { return category; }
    public String getAmount() { return amount; }
    public int getProgress() { return progress; }
    public int getIconRes() { return iconRes; }
    public int getColor() { return color; }
}
package com.example.javaexpensetracker;

public class Transaction {
    private String title;
    private String date;
    private String amount;
    private boolean isIncome;
    private int iconRes;

    public Transaction(String title, String date, String amount, boolean isIncome, int iconRes) {
        this.title = title;
        this.date = date;
        this.amount = amount;
        this.isIncome = isIncome;
        this.iconRes = iconRes;
    }

    public String getTitle() { return title; }
    public String getDate() { return date; }
    public String getAmount() { return amount; }
    public boolean isIncome() { return isIncome; }
    public int getIconRes() { return iconRes; }
}
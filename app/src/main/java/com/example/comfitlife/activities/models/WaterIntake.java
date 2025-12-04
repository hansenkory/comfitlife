package com.example.comfitlife.activities.models;

public class WaterIntake {
    private String id;
    private int amount;      // ml
    private String date;

    public WaterIntake() {}

    public WaterIntake(String id, int amount, String date) {
        this.id = id;
        this.amount = amount;
        this.date = date;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public int getAmount() { return amount; }
    public void setAmount(int amount) { this.amount = amount; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}

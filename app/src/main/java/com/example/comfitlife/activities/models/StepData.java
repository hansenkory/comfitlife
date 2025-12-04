package com.example.comfitlife.activities.models;



public class StepData {
    private String id;
    private int steps;      // langkah
    private String date;

    public StepData() {}

    public StepData(String id, int steps, String date) {
        this.id = id;
        this.steps = steps;
        this.date = date;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public int getSteps() { return steps; }
    public void setSteps(int steps) { this.steps = steps; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}

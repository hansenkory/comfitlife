package com.example.comfitlife.activities.models;

public class Meal {
    private String id;
    private String mealType;     // breakfast / lunch / dinner / snack
    private String name;          // nama makanan
    private int calories;         // jumlah kalori per porsi
    private String date;

    public Meal() {}

    public Meal(String id, String mealType, String name, int calories, String date) {
        this.id = id;
        this.mealType = mealType;
        this.name = name;
        this.calories = calories;
        this.date = date;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getMealType() { return mealType; }
    public void setMealType(String mealType) { this.mealType = mealType; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getCalories() { return calories; }
    public void setCalories(int calories) { this.calories = calories; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}

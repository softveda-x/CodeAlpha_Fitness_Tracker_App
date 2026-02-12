package com.example.fitnesstrackerapp;

public class FitnessRecord {
    public String id;

    public String activity;
    public int duration;
    public int calories;
    public String date;

    // Required empty constructor for Firebase
    public FitnessRecord() {}

    public FitnessRecord(String activity, int duration, int calories, String date) {
        this.activity = activity;
        this.duration = duration;
        this.calories = calories;
        this.date = date;
    }
}

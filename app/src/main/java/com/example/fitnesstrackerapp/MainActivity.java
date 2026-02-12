package com.example.fitnesstrackerapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private TextView txtCalories, txtDuration, txtLevel, txtStreak;
    private ProgressBar progressCalories;
    private Button btnAdd, btnHistory, btnGoal;
    private FirebaseFirestore db;

    private int totalCalories = 0;
    private int totalDuration = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtCalories = findViewById(R.id.txtCalories);
        txtDuration = findViewById(R.id.txtDuration);
        txtLevel = findViewById(R.id.txtLevel);
        txtStreak = findViewById(R.id.txtStreak);

        progressCalories = findViewById(R.id.progressCalories);

        btnAdd = findViewById(R.id.btnAdd);
        btnHistory = findViewById(R.id.btnHistory);
        btnGoal = findViewById(R.id.btnGoal);

        db = FirebaseFirestore.getInstance();

        btnAdd.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AddActivity.class)));

        btnHistory.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, HistoryActivity.class)));

        btnGoal.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, GoalActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadWeeklyData();
    }

    private void loadWeeklyData() {

        totalCalories = 0;
        totalDuration = 0;

        db.collection("fitness")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {

                    for (QueryDocumentSnapshot doc : queryDocumentSnapshots) {
                        FitnessRecord record = doc.toObject(FitnessRecord.class);
                        totalCalories += record.calories;
                        totalDuration += record.duration;
                    }

                    // Update UI
                    txtCalories.setText("Weekly Calories: " + totalCalories);
                    txtDuration.setText("Total Duration: " + totalDuration + " min");

                    updateLevel(totalCalories);
                    updateStreak();
                    updateGoalPercent();


                })
                .addOnFailureListener(e ->
                        Toast.makeText(MainActivity.this,
                                "Error loading data",
                                Toast.LENGTH_SHORT).show());
    }

    private void updateLevel(int calories) {

        if (calories < 1000) {
            txtLevel.setText("Level: Beginner");
        } else if (calories < 3000) {
            txtLevel.setText("Level: Active");
        } else {
            txtLevel.setText("Level: Athlete");
        }
    }

    private void updateStreak() {

        SharedPreferences prefs =
                getSharedPreferences("streak", MODE_PRIVATE);

        int streak = prefs.getInt("days", 0);

        txtStreak.setText("🔥 Streak: " + streak + " days");
    }

    private void updateGoalPercent() {

        SharedPreferences prefs =
                getSharedPreferences("goal", MODE_PRIVATE);

        int goal = prefs.getInt("dailyGoal", 500);

        if (goal == 0) return;

        int percent = (totalCalories * 100) / goal;

        Toast.makeText(this,
                "Goal Completion: " + percent + "%",
                Toast.LENGTH_SHORT).show();
    }


}

package com.example.fitnesstrackerapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class GoalActivity extends AppCompatActivity {

    private EditText edtGoal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_goal);

        edtGoal = findViewById(R.id.edtGoal);
        Button btnSaveGoal = findViewById(R.id.btnSaveGoal);

        btnSaveGoal.setOnClickListener(v -> {

            String goalStr = edtGoal.getText().toString();

            if (goalStr.isEmpty()) {
                Toast.makeText(this, "Enter Goal", Toast.LENGTH_SHORT).show();
                return;
            }

            int goal = Integer.parseInt(goalStr);

            SharedPreferences prefs = getSharedPreferences("goal", MODE_PRIVATE);
            prefs.edit().putInt("dailyGoal", goal).apply();

            Toast.makeText(this, "Goal Saved", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}

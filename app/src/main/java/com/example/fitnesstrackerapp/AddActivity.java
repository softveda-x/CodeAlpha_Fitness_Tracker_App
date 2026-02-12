package com.example.fitnesstrackerapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AddActivity extends AppCompatActivity {

    private EditText edtActivity, edtDuration, edtCalories;
    private Button btnSave;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fitness_record);

        edtActivity = findViewById(R.id.edtActivity);
        edtDuration = findViewById(R.id.edtDuration);
        edtCalories = findViewById(R.id.edtCalories);
        btnSave = findViewById(R.id.btnSave);

        db = FirebaseFirestore.getInstance();

        btnSave.setOnClickListener(v -> {

            String activity = edtActivity.getText().toString().trim();
            String durationStr = edtDuration.getText().toString().trim();
            String caloriesStr = edtCalories.getText().toString().trim();

            // Validation
            if (activity.isEmpty() || durationStr.isEmpty() || caloriesStr.isEmpty()) {
                Toast.makeText(this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            int duration;
            int calories;

            try {
                duration = Integer.parseInt(durationStr);
                calories = Integer.parseInt(caloriesStr);
            } catch (Exception e) {
                Toast.makeText(this,
                        "Enter valid numbers",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            // Current date
            String date = new SimpleDateFormat(
                    "yyyy-MM-dd",
                    Locale.getDefault()
            ).format(new Date());

            FitnessRecord record =
                    new FitnessRecord(activity, duration, calories, date);

            db.collection("fitness")
                    .add(record)
                    .addOnSuccessListener(documentReference -> {

                        // 🔥 STREAK UPDATE
                        SharedPreferences prefs =
                                getSharedPreferences("streak", MODE_PRIVATE);

                        int currentStreak = prefs.getInt("days", 0);
                        prefs.edit()
                                .putInt("days", currentStreak + 1)
                                .apply();

                        Toast.makeText(this,
                                "Workout Saved! 🔥",
                                Toast.LENGTH_LONG).show();

                        finish(); // return to dashboard
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(this,
                                "Error: " + e.getMessage(),
                                Toast.LENGTH_LONG).show();
                    });
        });
    }
}

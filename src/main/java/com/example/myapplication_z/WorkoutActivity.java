package com.example.myapplication_z;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

public class WorkoutActivity extends AppCompatActivity {

    Button btnWorkouts; // declare button

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workout); // connect to XML

        // initialize button
        btnWorkouts = findViewById(R.id.btnWorkouts);

        // button action
        btnWorkouts.setOnClickListener(view -> {
            Toast.makeText(WorkoutActivity.this, "Workout Started!", Toast.LENGTH_SHORT).show();
        });
    }
}
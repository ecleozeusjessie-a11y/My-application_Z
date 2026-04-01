package com.example.myapplication_z;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnWorkouts;
    ListView listWorkouts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        btnWorkouts = findViewById(R.id.btnWorkouts); // MUST match XML
        listWorkouts = findViewById(R.id.listWorkouts);

        // Button click shows exercises
        btnWorkouts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showBeginnerWorkouts();
            }
        });
    }

    private void showBeginnerWorkouts() {
        String[] beginnerExercises = {"Jumping Jacks", "Push-ups", "Squats", "Lunges", "Plank"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                beginnerExercises
        );

        listWorkouts.setAdapter(adapter);

        // Click exercise -> TimerActivity
        listWorkouts.setOnItemClickListener((parent, view, position, id) -> {
            String selectedExercise = (String) parent.getItemAtPosition(position);
            Intent intent = new Intent(MainActivity.this, TimerActivity.class);
            intent.putExtra("EXERCISE", selectedExercise);
            startActivity(intent);
        });
    }
}
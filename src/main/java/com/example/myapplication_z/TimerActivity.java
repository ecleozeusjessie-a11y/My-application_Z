package com.example.myapplication_z;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class TimerActivity extends AppCompatActivity {

    TextView tvExerciseName, tvTimer;
    EditText etTimeInput;
    Button btnStart, btnPause, btnReset, btnBack;

    String exerciseName;
    CountDownTimer countDownTimer;
    boolean isRunning = false;
    int totalTime = 0; // seconds
    int timeLeft = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_timer);

        tvExerciseName = findViewById(R.id.tvExerciseName);
        tvTimer = findViewById(R.id.tvTimer);
        etTimeInput = findViewById(R.id.etTimeInput);
        btnStart = findViewById(R.id.btnStart);
        btnPause = findViewById(R.id.btnPause);
        btnReset = findViewById(R.id.btnReset);
        btnBack = findViewById(R.id.btnBack);

        exerciseName = getIntent().getStringExtra("EXERCISE");
        tvExerciseName.setText(exerciseName);
        updateTimerText(timeLeft); // default 00:00

        // Watch for MM:SS input
        etTimeInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String input = etTimeInput.getText().toString();
                if (!input.isEmpty() && input.contains(":")) {
                    String[] parts = input.split(":");
                    try {
                        int minutes = Integer.parseInt(parts[0]);
                        int seconds = Integer.parseInt(parts[1]);
                        if (minutes > 5) { minutes = 5; Toast.makeText(TimerActivity.this,"Max 5 minutes",Toast.LENGTH_SHORT).show(); }
                        if (seconds > 59) { seconds = 59; Toast.makeText(TimerActivity.this,"Max 59 seconds",Toast.LENGTH_SHORT).show(); }
                        totalTime = minutes * 60 + seconds;
                        timeLeft = totalTime;
                        updateTimerText(timeLeft);
                    } catch(Exception e) { /* invalid input */ }
                }
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });

        btnStart.setOnClickListener(v -> {
            if(timeLeft > 0) startTimer(timeLeft);
            else Toast.makeText(this,"Set time first!",Toast.LENGTH_SHORT).show();
        });

        btnPause.setOnClickListener(v -> pauseTimer());
        btnReset.setOnClickListener(v -> resetTimer());
        btnBack.setOnClickListener(v -> finish());
    }

    private void startTimer(int seconds) {
        if(countDownTimer != null) countDownTimer.cancel();

        // Add 1 second to display full minute first
        countDownTimer = new CountDownTimer((seconds + 1) * 1000L, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeft = (int)(millisUntilFinished / 1000);
                if(timeLeft > 0) {
                    updateTimerText(timeLeft - 1); // subtract 1 to start at full time
                }
            }

            @Override
            public void onFinish() {
                tvTimer.setText("Done!");
                isRunning = false;
            }
        }.start();

        isRunning = true;
    }

    private void pauseTimer() {
        if(countDownTimer != null) countDownTimer.cancel();
        isRunning = false;
        Toast.makeText(this,"Paused",Toast.LENGTH_SHORT).show();
    }

    private void resetTimer() {
        if(countDownTimer != null) countDownTimer.cancel();
        timeLeft = totalTime;
        updateTimerText(timeLeft);
        isRunning = false;
    }

    private void updateTimerText(int seconds) {
        int minutesPart = seconds / 60;
        int secondsPart = seconds % 60;
        tvTimer.setText(String.format("%02d:%02d", minutesPart, secondsPart));
    }
}
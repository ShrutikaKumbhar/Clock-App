package com.example.clock;

import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class StopwatchActivity extends AppCompatActivity {

    private int seconds = 0;
    private boolean running = false;
    private TextView timeDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stopwatch);

        timeDisplay = findViewById(R.id.stopwatch_time);
        Button startBtn = findViewById(R.id.start_btn);
        Button stopBtn = findViewById(R.id.stop_btn);
        Button resetBtn = findViewById(R.id.reset_btn);

        startBtn.setOnClickListener(v -> running = true);
        stopBtn.setOnClickListener(v -> running = false);
        resetBtn.setOnClickListener(v -> {
            running = false;
            seconds = 0;
        });

        runTimer();
    }

    private void runTimer() {
        Handler handler = new Handler();
        handler.post(() -> {
            int hrs = seconds / 3600;
            int mins = (seconds % 3600) / 60;
            int secs = seconds % 60;

            timeDisplay.setText(String.format("%02d:%02d:%02d", hrs, mins, secs));

            if (running) seconds++;

            handler.postDelayed(this::runTimer, 1000);
        });
    }
}

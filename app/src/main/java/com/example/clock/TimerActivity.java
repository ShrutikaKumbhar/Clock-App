package com.example.clock;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.clock.R;

public class TimerActivity extends AppCompatActivity {

    private EditText inputMinutes, inputSeconds;
    private TextView timerText;
    private Button startBtn, pauseBtn, resetBtn;

    private CountDownTimer countDownTimer;
    private long timeLeftInMillis = 0;
    private boolean isRunning = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_timer);

        timerText = findViewById(R.id.timerText);
        inputMinutes = findViewById(R.id.inputMinutes);
        inputSeconds = findViewById(R.id.inputSeconds);
        startBtn = findViewById(R.id.timerStartBtn);
        pauseBtn = findViewById(R.id.timerPauseBtn);
        resetBtn = findViewById(R.id.timerResetBtn);

        startBtn.setOnClickListener(v -> startTimer());
        pauseBtn.setOnClickListener(v -> pauseTimer());
        resetBtn.setOnClickListener(v -> resetTimer());
    }

    private void startTimer() {
        if (!isRunning) {
            String minStr = inputMinutes.getText().toString();
            String secStr = inputSeconds.getText().toString();

            int minutes = TextUtils.isEmpty(minStr) ? 0 : Integer.parseInt(minStr);
            int seconds = TextUtils.isEmpty(secStr) ? 0 : Integer.parseInt(secStr);

            timeLeftInMillis = (minutes * 60 + seconds) * 1000L;

            if (timeLeftInMillis == 0) {
                Toast.makeText(this, "Enter valid time", Toast.LENGTH_SHORT).show();
                return;
            }

            inputMinutes.setEnabled(false);
            inputSeconds.setEnabled(false);
            isRunning = true;

            countDownTimer = new CountDownTimer(timeLeftInMillis, 1000) {
                public void onTick(long millisUntilFinished) {
                    timeLeftInMillis = millisUntilFinished;
                    updateTimerText();
                }

                public void onFinish() {
                    isRunning = false;
                    timerText.setText("00:00");
                    Toast.makeText(TimerActivity.this, "Time's up!", Toast.LENGTH_SHORT).show();
                    inputMinutes.setEnabled(true);
                    inputSeconds.setEnabled(true);
                }
            }.start();
        }
    }

    private void pauseTimer() {
        if (isRunning) {
            countDownTimer.cancel();
            isRunning = false;
            inputMinutes.setEnabled(true);
            inputSeconds.setEnabled(true);
        }
    }

    private void resetTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        timeLeftInMillis = 0;
        isRunning = false;
        timerText.setText("00:00");
        inputMinutes.setText("");
        inputSeconds.setText("");
        inputMinutes.setEnabled(true);
        inputSeconds.setEnabled(true);
    }

    private void updateTimerText() {
        int minutes = (int) (timeLeftInMillis / 1000) / 60;
        int seconds = (int) (timeLeftInMillis / 1000) % 60;

        String timeFormatted = String.format("%02d:%02d", minutes, seconds);
        timerText.setText(timeFormatted);
    }
}

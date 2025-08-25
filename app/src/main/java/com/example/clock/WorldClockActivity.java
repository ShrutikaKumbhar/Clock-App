package com.example.clock;

import android.os.Bundle;
import android.os.Handler;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class WorldClockActivity extends AppCompatActivity {

    private TextView indiaTime, nyTime, londonTime, tokyoTime;
    private Handler handler = new Handler();
    private Runnable updateClockRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_world_clock);

        indiaTime = findViewById(R.id.indiaTime);
        nyTime = findViewById(R.id.nyTime);
        londonTime = findViewById(R.id.londonTime);
        tokyoTime = findViewById(R.id.tokyoTime);

        updateClockRunnable = new Runnable() {
            @Override
            public void run() {
                updateClocks();
                handler.postDelayed(this, 1000); // Refresh every second
            }
        };

        handler.post(updateClockRunnable);
    }

    private void updateClocks() {
        indiaTime.setText(getTimeInZone("Asia/Kolkata"));
        nyTime.setText(getTimeInZone("America/New_York"));
        londonTime.setText(getTimeInZone("Europe/London"));
        tokyoTime.setText(getTimeInZone("Asia/Tokyo"));
    }

    private String getTimeInZone(String timeZoneId) {
        SimpleDateFormat sdf = new SimpleDateFormat("hh:mm:ss a", Locale.getDefault());
        sdf.setTimeZone(TimeZone.getTimeZone(timeZoneId));
        return sdf.format(new Date());
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(updateClockRunnable);
    }
}

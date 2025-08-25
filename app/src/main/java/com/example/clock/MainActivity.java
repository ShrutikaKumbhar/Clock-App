package com.example.clock;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private List<AlarmModel> alarmList;
    private AlarmAdapter alarmAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ImageButton addAlarmBtn = findViewById(R.id.fab);
        ImageButton stopwatchBtn = findViewById(R.id.stopwatchButton);
        ImageButton worldClockBtn = findViewById(R.id.worldClockButton);
        ImageButton timerBtn = findViewById(R.id.timerButton);
        RecyclerView recyclerView = findViewById(R.id.alarmRecyclerView);

        alarmList = new ArrayList<>();
        alarmAdapter = new AlarmAdapter(alarmList, new AlarmAdapter.OnAlarmDeleteListener() {
            @Override
            public void onDelete(AlarmModel alarmModel) {
                deleteAlarm(alarmModel);
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(alarmAdapter);

        addAlarmBtn.setOnClickListener(view -> showTimePicker());

        stopwatchBtn.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, StopwatchActivity.class);
            startActivity(intent);
        });

        worldClockBtn.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, WorldClockActivity.class);
            startActivity(intent);
        });

        timerBtn.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, TimerActivity.class);
            startActivity(intent);
        });
    }

    private void showTimePicker() {
        TimePickerDialog timePickerDialog = new TimePickerDialog(this,
                (view, hourOfDay, minute) -> {
                    Calendar calendar = Calendar.getInstance();
                    calendar.set(Calendar.HOUR_OF_DAY, hourOfDay);
                    calendar.set(Calendar.MINUTE, minute);
                    calendar.set(Calendar.SECOND, 0);

                    long alarmTime = calendar.getTimeInMillis();

                    AlarmManager alarmManager = (AlarmManager) getSystemService(ALARM_SERVICE);
                    Intent intent = new Intent(MainActivity.this, AlarmReceiver.class);
                    PendingIntent pendingIntent = PendingIntent.getBroadcast(
                            MainActivity.this,
                            0,
                            intent,
                            PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
                    );

                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                        if (!alarmManager.canScheduleExactAlarms()) {
                            Toast.makeText(this, "Please allow exact alarm permission in settings", Toast.LENGTH_LONG).show();
                            Intent settingsIntent = new Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM);
                            startActivity(settingsIntent);
                            return;
                        }
                    }

                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                        alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, alarmTime, pendingIntent);
                    } else {
                        alarmManager.setExact(AlarmManager.RTC_WAKEUP, alarmTime, pendingIntent);
                    }

                    AlarmModel alarmModel = new AlarmModel(hourOfDay, minute, pendingIntent);
                    alarmList.add(alarmModel);
                    alarmAdapter.notifyItemInserted(alarmList.size() - 1);

                    Toast.makeText(MainActivity.this, "Alarm set!", Toast.LENGTH_SHORT).show();
                },
                12, 0, true);
        timePickerDialog.show();
    }

    private void deleteAlarm(AlarmModel alarmModel) {
        AlarmManager alarmManager = (AlarmManager) getSystemService(ALARM_SERVICE);
        alarmManager.cancel(alarmModel.getPendingIntent());

        int index = alarmList.indexOf(alarmModel);
        if (index != -1) {
            alarmList.remove(index);
            alarmAdapter.notifyItemRemoved(index);
        }

        Toast.makeText(this, "Alarm deleted", Toast.LENGTH_SHORT).show();
    }
}

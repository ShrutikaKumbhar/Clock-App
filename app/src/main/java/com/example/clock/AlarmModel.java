package com.example.clock;

import android.app.PendingIntent;

public class AlarmModel {
    private int hour;
    private int minute;
    private PendingIntent pendingIntent;

    public AlarmModel(int hour, int minute, PendingIntent pendingIntent) {
        this.hour = hour;
        this.minute = minute;
        this.pendingIntent = pendingIntent;
    }

    public int getHour() {
        return hour;
    }

    public int getMinute() {
        return minute;
    }

    public PendingIntent getPendingIntent() {
        return pendingIntent;
    }
}

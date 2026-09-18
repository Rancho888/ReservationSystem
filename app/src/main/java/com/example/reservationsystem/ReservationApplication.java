package com.example.reservationsystem;

import android.app.Application;

import com.example.reservationsystem.data.local.AppDatabase;

public class ReservationApplication extends Application {

    private static ReservationApplication instance;
    private AppDatabase database;

    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;
    }

    public AppDatabase getDatabase() {
        if (database == null) {
            database = AppDatabase.getInstance(this);
        }
        return database;
    }

    public static ReservationApplication getInstance() {
        return instance;
    }
}

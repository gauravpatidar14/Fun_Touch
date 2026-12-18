package com.example.funtouch;

import android.content.Context;
import android.content.SharedPreferences;

public class AppSettings {
    private static final String PREF_NAME = "com.example.funtouch.PREFERENCE_FILE_KEY_Fun_Touch";
    private static final String KEY_2DAYS_MODE = "is_2days_mode";
   
    private static AppSettings instance;
    private final SharedPreferences prefs;

    private AppSettings(Context context) {
        prefs = context.getApplicationContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public static synchronized AppSettings getInstance(Context context) {
        if (instance == null) {
            instance = new AppSettings(context);
        }
        return instance;
    }

    public boolean is2DaysMode() {
        return prefs.getBoolean(KEY_2DAYS_MODE, true);
    }

    public void set2DaysMode(boolean enabled) {
        prefs.edit().putBoolean(KEY_2DAYS_MODE, enabled).apply();
    }   
}

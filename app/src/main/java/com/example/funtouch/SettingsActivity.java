package com.example.funtouch;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.switchmaterial.SwitchMaterial;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_settings_activity);

        AppSettings settings = AppSettings.getInstance(this);

        SwitchMaterial switch2Days = findViewById(R.id.switch2Days);
        switch2Days.setChecked(settings.is2DaysMode());
   
        switch2Days.setOnCheckedChangeListener((buttonView, isChecked) -> {
            settings.set2DaysMode(isChecked);           
        });        
    }
}

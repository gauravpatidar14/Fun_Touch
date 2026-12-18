package com.example.funtouch;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.CalendarView;
import android.widget.CalendarView.OnDateChangeListener;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.TimePicker.OnTimeChangedListener;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class MainActivity extends Activity {
  TextView tv;
  CalendarView calendarView;
  TimePicker timePicker;
  SharedPreferences sharedPref;
  long date;
  Entry entry;
  public static Entry e0, e1;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);
    tv = findViewById(R.id.tv);
    calendarView = findViewById(R.id.calendarView);
    timePicker = findViewById(R.id.timePicker);
    entry = new Entry();
    sharedPref = getSharedPreferences("com.example.funtouch.PREFERENCE_FILE_KEY_Fun_Touch",
        Context.MODE_PRIVATE);
    calendarView.setOnDateChangeListener(new OnDateChangeListener() {
      public void onSelectedDayChange(CalendarView view, int year, int month, int dayOfMonth) {
        Toast.makeText(view.getContext(), "Year=" + year + " Month=" + month + " Day=" + dayOfMonth,
            Toast.LENGTH_LONG).show();
        entry.year = year;
        entry.month = month;
        entry.dayOfMonth = dayOfMonth;
      }

    });
    tv.setOnClickListener(new OnClickListener() {
      @Override
      public void onClick(View v) {
        // saveData(s1);
        // readData();
      }
    });
    timePicker.setOnTimeChangedListener(new OnTimeChangedListener() {
      @Override
      public void onTimeChanged(TimePicker view, int hourOfDay, int minute) {

        entry.hour = hourOfDay;
        entry.minutes = minute;
      }

    });

  }

  @Override
  public boolean onCreateOptionsMenu(Menu menu) {
    getMenuInflater().inflate(R.menu.menu_main, menu);
    return true;
  }

  @Override
  public boolean onOptionsItemSelected(MenuItem item) {
    if (item.getItemId() == R.id.action_settings) {
      Intent intent = new Intent(this, SettingsActivity.class);
      startActivity(intent);
      return true;
    }
    return false;
  }

  public void saveData(String s) {
    SharedPreferences activityPref = getPreferences(Context.MODE_PRIVATE);
    SharedPreferences.Editor editor = sharedPref.edit();
    editor.putString("e1", s);
    editor.apply();
    Toast.makeText(this, "Saved", Toast.LENGTH_SHORT).show();
  }

}

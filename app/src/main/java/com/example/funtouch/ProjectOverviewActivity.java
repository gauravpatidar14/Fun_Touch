package com.example.funtouch;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class ProjectOverviewActivity extends AppCompatActivity {
  SharedPreferences sharedPref, sharedPref2;
  public Entry e0, e1;
  Button bt_group_json;
  TextView tv_ov, tv_today_remainning_time;
  static boolean isFirstTime = true;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_project_overview);
    tv_ov = findViewById(R.id.tv_ov);
    tv_today_remainning_time = findViewById(R.id.tv_today_remanning_time);
    bt_group_json = findViewById(R.id.bt_group_json);

    sharedPref2 = getSharedPreferences("com.example.funtouch.PREFERENCE_FILE_KEY_Fun_Touch",
        Context.MODE_PRIVATE);
    bt_group_json.setOnClickListener(new OnClickListener() {

      @Override
      public void onClick(View v) {
        startActivity(new Intent(getBaseContext(), GroupJsonFilesActivity.class));
      }
    });

    sharedPref = getSharedPreferences("com.example.funtouch.PREFERENCE_FILE_KEY_Fun_Touch",
        Context.MODE_PRIVATE);
    readData();
    updateTodayTimeline();

  }

  public void readData() {
    Entry t0, t1;
    t0 = new Entry();
    t1 = new Entry();

    if (sharedPref != null) {
      DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd,HH:mm");
      String s0 = sharedPref.getString("e0", null);
      String s1 = sharedPref.getString("e1", null);
      LocalDateTime dt0 = LocalDateTime.parse(s0, dtf);
      LocalDateTime dt1 = LocalDateTime.parse(s1, dtf);
      t0.year = dt0.getYear();
      t0.month = dt0.getMonthValue();
      t0.dayOfMonth = dt0.getDayOfMonth();
      t0.hour = dt0.getHour();
      t0.minutes = dt0.getMinute();
      e0 = t0;

      LocalDateTime now = LocalDateTime.now();
      t0.month = now.getMonthValue();
      t0.dayOfMonth = now.getDayOfMonth();

      t1.year = dt1.getYear();
      t1.month = dt1.getMonthValue();
      t1.dayOfMonth = dt1.getDayOfMonth();
      t1.hour = dt1.getHour();
      t1.minutes = dt1.getMinute();
      e1 = t1;
      LocalDateTime future = LocalDateTime.of(t1.year, t1.month + 1, t1.dayOfMonth, t1.hour,
          t1.minutes);
      long daysBetween = ChronoUnit.DAYS.between(now, future);
      long hoursBetween = ChronoUnit.HOURS.between(now, future);
      long minutesBetween = ChronoUnit.MINUTES.between(now, future);
      String diff = daysBetween + "D" + (hoursBetween % 24) + "H" + (minutesBetween % 60) + "M";
      tv_ov.append("\t • " + diff);
    }
  }

  public void updateTodayTimeline() {
    String s0 = "2026-12-18,10:00";// daily 10AM
    String s1 = "2026-12-18,22:00";// daily 10PM
    String updatedTime = null;
    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd,HH:mm");
    LocalDateTime dt0 = LocalDateTime.parse(s0, dtf);
    LocalDateTime dt1 = LocalDateTime.parse(s1, dtf);
    long hour;
    long minutes;
    long seconds;
    LocalDateTime current = LocalDateTime.now();
    hour = ChronoUnit.HOURS.between(current, dt1);
    minutes = ChronoUnit.MINUTES.between(current, dt1);
    seconds = ChronoUnit.SECONDS.between(current, dt1);
    updatedTime = hour + "H" + (minutes % 60) + "M" + (seconds % 60) + "s";
    tv_today_remainning_time.append(updatedTime);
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

  public void saveFlagData(boolean flag) {
    SharedPreferences activityPref = getPreferences(Context.MODE_PRIVATE);
    SharedPreferences.Editor editor = sharedPref2.edit();
    editor.putBoolean("2d_flag", true);
    editor.apply();
    Toast.makeText(this, "Saved", Toast.LENGTH_SHORT).show();
  }

  public boolean readFlagData() {
    boolean flag = true;
    if (sharedPref2 != null) {
      flag = sharedPref2.getBoolean("2d_flag", true);
      return flag;
    }
    return flag;
  }
}

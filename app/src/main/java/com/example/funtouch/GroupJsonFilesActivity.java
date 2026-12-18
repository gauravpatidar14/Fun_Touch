package com.example.funtouch;

import android.app.Activity;
import android.os.Bundle;
import android.os.Environment;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.funtouch.adapters.DailyPlanAdapter;
import com.example.funtouch.interfaces.ListItem;
import com.example.funtouch.model.DailyItem;
import com.example.funtouch.model.HeaderModel;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupJsonFilesActivity extends Activity {
  TextView tv_group_json;
  ArrayList<String> dec15List = new ArrayList<>();
  ArrayList<String> dec16List = new ArrayList<>();
  ArrayList<String> dec17List = new ArrayList<>();
  ArrayList<String> dec18List = new ArrayList<>();
  List<ListItem> groupedDec15List = new ArrayList<ListItem>();
  List<ListItem> groupedOnly2DaysList = new ArrayList<ListItem>();
  LinkedHashMap<String, ArrayList<String>> daysMap;
  RecyclerView rec;
  DailyPlanAdapter adp;
  LinearLayoutManager layoutManager;
  int count = 0;
  boolean firstTime = true;
  boolean isLast2Days = true;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.layout_group_jsons_file_activity);
    rec = findViewById(R.id.rec);
    layoutManager = new LinearLayoutManager(this);
    layoutManager.setStackFromEnd(true);
    rec.setLayoutManager(layoutManager);

    String rootPath = Environment.getExternalStorageDirectory().toString() + "/Plan_Data/";
    String s = readLocalStorageJsonFile(new File(rootPath + "dec15.json"));
    String ss = readLocalStorageJsonFile(new File(rootPath + "dec16.json"));
    String ss3 = readLocalStorageJsonFile(new File(rootPath + "dec17.json"));
    String ss4 = readLocalStorageJsonFile(new File(rootPath + "plan2.json"));
    Gson gson = new Gson();
    Type listType = new TypeToken<ArrayList<String>>() {
    }.getType();
    dec15List = gson.fromJson(s, listType);
    dec16List = gson.fromJson(ss, listType);
    dec17List = gson.fromJson(ss3, listType);
    dec18List=gson.fromJson(ss4,listType);
    daysMap = new LinkedHashMap<>();
    addDays();//real list
    showOnly2DaysItems();//last 2days list
    
  
boolean isLast2DaysMode = AppSettings.getInstance(this).is2DaysMode();
if (isLast2DaysMode) {
    adp = new DailyPlanAdapter(this, groupedOnly2DaysList);    
  }
      else
      adp = new DailyPlanAdapter(this, groupedDec15List); // adp.setStateRestorationPolicy(RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY);
    rec.setAdapter(adp);
    scrollToLast();
    Toast.makeText(getBaseContext(), "count:" + count, Toast.LENGTH_SHORT).show();
  }

  public void scrollToLast() {
    int lastIndex = adp.getItemCount() - 1;
    if (lastIndex >= 0) {
      rec.post(() -> {
        rec.scrollToPosition(lastIndex);
      });
    }
  }

  public void showOnly2DaysItems() {
    List<String> lastTwoKeys = daysMap.keySet().stream().skip(Math.max(0, daysMap.size() - 2))
        .collect(Collectors.toList());

    for (String key : lastTwoKeys) {
      add2DaySection(key, daysMap.get(key));
    }

  }

  public void add2DaySection(String title, ArrayList<String> list) {
    groupedOnly2DaysList.add(new HeaderModel(title));
    for (String item : list) {
      int ind = item.indexOf('•');
      if (ind != -1) {
        String a = item.substring(0, ind);
        String b = item.substring(ind + 1, item.length());
        groupedOnly2DaysList.add(new DailyItem(a, b));
      }
    }

  }

  public String readLocalStorageJsonFile(File f) {

    try {
      BufferedReader reader = new BufferedReader(new FileReader(f));

      StringBuilder sb = new StringBuilder();
      String line;
      while ((line = reader.readLine()) != null) {
        sb.append(line + "\n");
      }
      reader.close();
      String jsonString = sb.toString();
      Gson gson = new Gson();
      Type listType = new TypeToken<ArrayList<String>>() {
      }.getType();
      List<String> plan = gson.fromJson(jsonString, listType);
      return jsonString;
    } catch (Exception e) {
      Toast.makeText(getBaseContext(), e.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
    }
    return null;
  }

  public void addDays() {
    daysMap.put("Dec 15", dec15List);
    daysMap.put("Dec 16", dec16List);
    daysMap.put("Dec 17", dec17List);
    daysMap.put("Dec 18", dec18List);
    for (Map.Entry<String, ArrayList<String>> entry : daysMap.entrySet()) {
      addDaySection(entry.getKey(), entry.getValue());
    }

  }

  public void addDaySection(String title, ArrayList<String> list) {
    groupedDec15List.add(new HeaderModel(title));
    for (String item : list) {
      int ind = item.indexOf('•');
      if (ind != -1) {
        count++;
        String a = item.substring(0, ind);
        String b = item.substring(ind + 1, item.length());
        groupedDec15List.add(new DailyItem(a, b));
      }
    }

  }

  public String groupJsonFiles() {
    List<Map<String, List<String>>> outerList = new ArrayList<>();

    Map<String, List<String>> item1 = new HashMap<>();
    item1.put("dec15", dec15List);

    Map<String, List<String>> item2 = new HashMap<>();
    item2.put("dec16", dec16List);

    outerList.add(item1);
    outerList.add(item2);

    Gson gson = new Gson();
    String json = gson.toJson(outerList);

    return json;

  }

  public void printAllData() {
    tv_group_json.setText("\n");
    tv_group_json.append("dec15:\n\n");
    for (String s : dec15List) {
      tv_group_json.append(s + "\n");
    }
    tv_group_json.append("\ndec16:\n");
    for (String s : dec16List) {
      tv_group_json.append(s + "\n");
    }
  }
}

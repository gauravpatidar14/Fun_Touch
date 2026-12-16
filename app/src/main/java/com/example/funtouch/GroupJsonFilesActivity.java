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
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupJsonFilesActivity extends Activity {
  TextView tv_group_json;
  ArrayList<String> dec15List = new ArrayList<>();
  ArrayList<String> dec16List = new ArrayList<>();
  List<ListItem> groupedDec15List = new ArrayList<ListItem>();
  RecyclerView rec;
  DailyPlanAdapter adp;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.layout_group_jsons_file_activity);
    rec = findViewById(R.id.rec);
    rec.setLayoutManager(new LinearLayoutManager(this));
    String rootPath = Environment.getExternalStorageDirectory().toString() + "/Plan_Data/";
    String s = readLocalStorageJsonFile(new File(rootPath + "dec15.json"));
    String ss = readLocalStorageJsonFile(new File(rootPath + "plan2.json"));
    Gson gson = new Gson();
    Type listType = new TypeToken<ArrayList<String>>() {
    }.getType();
    dec15List = gson.fromJson(s, listType);
    dec16List = gson.fromJson(ss, listType);
    // String printList = groupJsonFiles();
    // tv_group_json.setText(printList);
    // printAllData();
    groupedDec15List.add(new HeaderModel("Dec 15"));
    for (String s1 : dec15List) {
      int ind = s1.indexOf('•');
      String a = s1.substring(0, ind);
      String b = s1.substring(ind + 1, s1.length());
      groupedDec15List.add(new DailyItem(a, b));

    }
    groupedDec15List.add(new HeaderModel("Dec 16"));
    for (String s2 : dec16List) {
      int ind = s2.indexOf('•');
      String a = s2.substring(0, ind);
      String b = s2.substring(ind + 1, s2.length());
      groupedDec15List.add(new DailyItem(a, b));

    }
    adp = new DailyPlanAdapter(this, groupedDec15List);
    rec.setAdapter(adp);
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

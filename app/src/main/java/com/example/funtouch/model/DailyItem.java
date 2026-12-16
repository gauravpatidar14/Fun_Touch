package com.example.funtouch.model;

import com.example.funtouch.interfaces.ListItem;

public class DailyItem implements ListItem {
  private String name;
  private String time;

  public DailyItem(String name, String time) {
    this.name = name;
    this.time = time;
  }

  @Override
  public int getItemType() {
    return TYPE_ITEM;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setTime(String time) {
    this.time = time;
  }

  public String getName() {
    return this.name;
  }

  public String getTime() {
    return this.time;
  }
}

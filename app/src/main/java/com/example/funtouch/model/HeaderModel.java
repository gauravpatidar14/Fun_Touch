package com.example.funtouch.model;

import com.example.funtouch.interfaces.ListItem;

public class HeaderModel implements ListItem {
  public String dayTitle;

  public HeaderModel(String dayTitle) {
    this.dayTitle = dayTitle;
  }

  @Override
  public int getItemType() {
    return TYPE_HEADER;
  }

  public String getDayTitle() {
    return dayTitle;
  }
}
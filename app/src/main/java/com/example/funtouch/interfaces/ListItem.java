package com.example.funtouch.interfaces;

public interface ListItem {
  final int TYPE_HEADER = 0;
  final int TYPE_ITEM = 1;
  int getItemType();
}
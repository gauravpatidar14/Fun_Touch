package com.example.funtouch.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.funtouch.adapters.DailyPlanAdapter.DailyPlanViewHolder;
import java.util.List;
import com.example.funtouch.R;
import com.example.funtouch.adapters.DailyPlanAdapter.DailyHeaderViewHolder;
import com.example.funtouch.interfaces.ListItem;
import com.example.funtouch.model.DailyItem;
import com.example.funtouch.model.HeaderModel;

public class DailyPlanAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
  Context c;
  List<ListItem> list;

  public DailyPlanAdapter(Context c, List<ListItem> list) {
    this.c = c;
    this.list = list;
  }

  static class DailyPlanViewHolder extends RecyclerView.ViewHolder {
    TextView tv_daily_entry, tv_daily_entry_time;

    public DailyPlanViewHolder(View v) {
      super(v);
      tv_daily_entry = v.findViewById(R.id.tv_daily_entry);
      tv_daily_entry_time = v.findViewById(R.id.tv_daily_entry_time);
    }
  }

  static class DailyHeaderViewHolder extends RecyclerView.ViewHolder {
    public TextView tv_header;

    public DailyHeaderViewHolder(View v) {
      super(v);
      tv_header = v.findViewById(R.id.tv_daily_header);
    }
  }

  @Override
  public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
    View v = null;

    if (viewType == ListItem.TYPE_HEADER) {
      v = LayoutInflater.from(c).inflate(R.layout.layout_daily_header, parent, false);
      return new DailyHeaderViewHolder(v);
    } else {
      v = LayoutInflater.from(c).inflate(R.layout.layout_daily_entry, parent, false);
      return new DailyPlanViewHolder(v);
    }
  }

  @Override
  public void onBindViewHolder(RecyclerView.ViewHolder p, int position) {
    if (p instanceof DailyHeaderViewHolder) {
      DailyHeaderViewHolder hold2 = (DailyHeaderViewHolder) p;
      HeaderModel model = (HeaderModel) list.get(position);
      hold2.tv_header.setText(model.getDayTitle());
    } else if (p instanceof DailyPlanViewHolder) {
      DailyPlanViewHolder hold3 = (DailyPlanViewHolder) p;
      DailyItem it = (DailyItem) list.get(position);
      hold3.tv_daily_entry.setText(it.getName());
      hold3.tv_daily_entry_time.setText(it.getTime());
    }
  }

  @Override
  public int getItemCount() {
    return list.size();
  }

  @Override
  public int getItemViewType(int position) {

    if (ListItem.TYPE_HEADER == list.get(position).getItemType())
      return ListItem.TYPE_HEADER;
    else
      return ListItem.TYPE_ITEM;
  }
}

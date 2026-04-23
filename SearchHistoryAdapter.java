package com.example.assignment2_23l_0502;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class SearchHistoryAdapter extends BaseAdapter {

    Context context;
    ArrayList<String> list;
    SharedPreferences sp;
    String key;

    public SearchHistoryAdapter(Context context, ArrayList<String> list, SharedPreferences sp, String key) {
        this.context = context;
        this.list = list;
        this.sp = sp;
        this.key = key;
    }

    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int position) {
        return list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View view, ViewGroup parent) {

        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_searched, parent, false);
        }

        TextView text = view.findViewById(R.id.history_text);
        ImageView delete = view.findViewById(R.id.del_searched_item);

        String item = list.get(position);
        text.setText(item);


        delete.setOnClickListener(v -> {
            list.remove(position);
            notifyDataSetChanged();
            saveToSP();
        });

        return view;
    }


    void saveToSP() {
        StringBuilder sb = new StringBuilder();
        for (String s : list) {
            sb.append(s).append(",");
        }
        sp.edit().putString(key, sb.toString()).apply();
    }
}
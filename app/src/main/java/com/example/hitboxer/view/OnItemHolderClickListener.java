package com.example.hitboxer.view;

import android.view.View;

import androidx.recyclerview.widget.RecyclerView;

public interface OnItemHolderClickListener {
    void onItemClick(RecyclerView.Adapter adapter, RecyclerView.ViewHolder holder, View v, int position);
}

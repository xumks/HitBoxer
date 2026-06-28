package com.example.hitboxer.view;

import android.view.View;

import androidx.recyclerview.widget.RecyclerView;

/**
 * @Title:
 * @Package: com.ldartj.inspection.common.view
 * @Description:
 * @author: 创客软件工作室
 * @date: 2022/1/18 20:41
 * @version: V1.0
 */
public interface OnItemLongClickListener {
    void onItemLongClick(RecyclerView.Adapter adapter, View v, int position);
}

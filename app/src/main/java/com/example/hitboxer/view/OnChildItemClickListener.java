package com.example.hitboxer.view;

import android.view.View;

import androidx.recyclerview.widget.RecyclerView;

/**
 * @Package: com.example.hitboxer.view
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/8
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/8
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public interface OnChildItemClickListener {
    void onItemClick(RecyclerView.Adapter adapter, View v, int position);
}

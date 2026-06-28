package com.example.hitboxer.info;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hitboxer.model.Producer;
import com.example.hitboxer.model.Type;

import java.util.ArrayList;

/**
 * @Package: com.example.hitboxer.info
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/6
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/6
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public class ProducerInfoAdapter extends BaseInfoAdapter{
    private ArrayList<Producer> producers;

    public ProducerInfoAdapter(ArrayList<Producer> producers) {
        this.producers = producers;
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        ((InfoViewHolder)holder).content.setText((position + 1) + ".  " + producers.get(position).name);
    }

    @Override
    public int getItemCount() {
        return producers.size();
    }
}

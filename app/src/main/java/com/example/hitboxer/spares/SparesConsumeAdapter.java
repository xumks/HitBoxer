package com.example.hitboxer.spares;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hitboxer.R;
import com.example.hitboxer.maintain.RepairDetailsAdapter;
import com.example.hitboxer.model.SparesConsume;

import java.util.ArrayList;

/**
 * @Package: com.example.hitboxer.spares
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/8
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/8
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public class SparesConsumeAdapter extends RecyclerView.Adapter {

    private ArrayList<SparesConsume> consumes;

    public SparesConsumeAdapter(ArrayList<SparesConsume> consumes) {
        this.consumes = consumes;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new RepairDetailsAdapter.SparesViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_spares_form, null));
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (position == 0) return;
        ((RepairDetailsAdapter.SparesViewHolder) holder).name.setText(consumes.get(position).name);
        ((RepairDetailsAdapter.SparesViewHolder) holder).model.setText(consumes.get(position).model);
        ((RepairDetailsAdapter.SparesViewHolder) holder).count.setText(consumes.get(position).count + "");
    }

    @Override
    public int getItemCount() {
        return consumes.size();
    }
}

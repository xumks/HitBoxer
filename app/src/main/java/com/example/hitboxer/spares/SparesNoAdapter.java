package com.example.hitboxer.spares;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hitboxer.info.BaseInfoAdapter;
import com.example.hitboxer.model.Spares;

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
public class SparesNoAdapter extends BaseInfoAdapter {
    private ArrayList<Spares> spares;

    public SparesNoAdapter (ArrayList<Spares> spares) {
        this.spares = spares;
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        ((InfoViewHolder)holder).content.setText(spares.get(position).model);
    }

    @Override
    public int getItemCount() {
        return spares.size();
    }
}

package com.example.hitboxer.spares;

import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hitboxer.info.BaseInfoAdapter;
import com.example.hitboxer.model.DeviceInfo;

import java.util.ArrayList;

/**
 * @Package: com.example.hitboxer.spares
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/7
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/7
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public class DeviceNoAdapter extends BaseInfoAdapter {
    private ArrayList<DeviceInfo> infos;

    public DeviceNoAdapter (ArrayList<DeviceInfo> infos) {
        this.infos = infos;
    }


    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        ((InfoViewHolder)holder).content.setText(infos.get(position).number);
    }

    @Override
    public int getItemCount() {
        return infos.size();
    }
}

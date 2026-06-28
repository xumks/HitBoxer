package com.example.hitboxer.maintenance;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hitboxer.R;
import com.example.hitboxer.maintain.FaultHandlingAdapter;
import com.example.hitboxer.model.MaintenanceRecord;
import com.example.hitboxer.util.DateUtil;
import com.example.hitboxer.view.OnItemClickListener;

import java.util.ArrayList;

/**
 * @Package: com.example.hitboxer.maintenance
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/10
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/10
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public class MaintenanceRecordAdapter extends RecyclerView.Adapter {
    private ArrayList<MaintenanceRecord> records;
    private OnItemClickListener l;

    public MaintenanceRecordAdapter(ArrayList<MaintenanceRecord> records) {
        this.records = records;
    }

    public void setOnItemClickListener(OnItemClickListener l) {
        this.l = l;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        FaultHandlingAdapter.FaultyDeviceViewHolder holder = new FaultHandlingAdapter.FaultyDeviceViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_faulty_device, null));
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (l == null) return;
                l.onItemClick(MaintenanceRecordAdapter.this, view, holder.getAbsoluteAdapterPosition());
            }
        });
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        MaintenanceRecord r = records.get(position);
        ((FaultHandlingAdapter.FaultyDeviceViewHolder) holder).no.setText("设备编号：" + r.deviceNo);
        StringBuilder sb = new StringBuilder();
        if (r.planTimeMonth > 0) {
            sb.append("月保养  ");
        }
        if (r.planTimeQuarter > 0) {
            sb.append("季度保养  ");
        }
        if (r.planTimeHalf > 0) {
            sb.append("半年保养  ");
        }
        if (r.planTimeYear > 0) {
            sb.append("一年保养  ");
        }
        ((FaultHandlingAdapter.FaultyDeviceViewHolder) holder).model.setText("保养类型：" + sb);
        ((FaultHandlingAdapter.FaultyDeviceViewHolder) holder).fault.setText("完成时间：" + r.finishDate);
    }

    @Override
    public int getItemCount() {
        return records.size();
    }
}

package com.example.hitboxer.maintain;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hitboxer.R;
import com.example.hitboxer.info.InfoAdapter;
import com.example.hitboxer.model.DeviceFault;
import com.example.hitboxer.model.DeviceInfo;
import com.example.hitboxer.view.OnItemClickListener;

import java.util.ArrayList;

/**
 * @Package: com.example.hitboxer.maintain
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/7
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/7
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public class FaultHandlingAdapter extends RecyclerView.Adapter {
    private ArrayList<DeviceFault> faults;
    private OnItemClickListener l;

    public FaultHandlingAdapter (ArrayList<DeviceFault> faults) {
        this.faults = faults;
    }

    public void setOnItemClickListener (OnItemClickListener l) {
        this.l = l;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        FaultyDeviceViewHolder holder = new FaultyDeviceViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_faulty_device, null));
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (l == null) return;
                l.onItemClick(FaultHandlingAdapter.this, view, holder.getAbsoluteAdapterPosition());
            }
        });
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        ((FaultyDeviceViewHolder)holder).no.setText("设备编号："+faults.get(position).number);
        ((FaultyDeviceViewHolder)holder).model.setText("设备型号："+faults.get(position).model);
        ((FaultyDeviceViewHolder)holder).fault.setText("故障现象："+faults.get(position).fault);
    }

    @Override
    public int getItemCount() {
        return faults.size();
    }

   public static class FaultyDeviceViewHolder extends RecyclerView.ViewHolder {
        public TextView no, model, fault;
        public FaultyDeviceViewHolder(@NonNull View itemView) {
            super(itemView);
            no = itemView.findViewById(R.id.tv_no);
            model = itemView.findViewById(R.id.tv_model);
            fault = itemView.findViewById(R.id.tv_fault);
        }
    }
}

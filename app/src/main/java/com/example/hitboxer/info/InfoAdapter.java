package com.example.hitboxer.info;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hitboxer.R;
import com.example.hitboxer.model.DeviceInfo;
import com.example.hitboxer.view.OnItemClickListener;
import com.example.hitboxer.view.OnItemLongClickListener;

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
public class InfoAdapter extends RecyclerView.Adapter {

    private ArrayList<DeviceInfo> infos;
    private OnItemClickListener l;
    private OnItemLongClickListener l1;

    public InfoAdapter (ArrayList<DeviceInfo> infos) {
        this.infos = infos;
    }

    public void setOnItemClickListener (OnItemClickListener l) {
        this.l = l;
    }
    public void setOnItemLongClickListener (OnItemLongClickListener l1) {
        this.l1 = l1;
    }


    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        InfoViewHolder holder = new InfoViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_device_info, null));
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (l == null) return;
                l.onItemClick(InfoAdapter.this, view, holder.getAbsoluteAdapterPosition());
            }
        });
        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View view) {

                l1.onItemLongClick(InfoAdapter.this, view, holder.getAbsoluteAdapterPosition());
                return true;
            }
        });
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        ((InfoViewHolder)holder).no.setText("编号："+infos.get(position).number);
        ((InfoViewHolder)holder).name.setText("名称：" + infos.get(position).name);
        ((InfoViewHolder)holder).model.setText("型号：" + infos.get(position).model);
        ((InfoViewHolder)holder).position.setText("位置：" + infos.get(position).position);
    }

    @Override
    public int getItemCount() {
        return infos.size();
    }

    class InfoViewHolder extends RecyclerView.ViewHolder {
        TextView no, name, model, position;
        public InfoViewHolder(@NonNull View itemView) {
            super(itemView);
            no = itemView.findViewById(R.id.tv_no);
            name = itemView.findViewById(R.id.tv_name);
            model = itemView.findViewById(R.id.tv_model);
            model = itemView.findViewById(R.id.tv_model);
            position = itemView.findViewById(R.id.tv_position);
        }
    }
}

package com.example.hitboxer.spares;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hitboxer.R;
import com.example.hitboxer.model.Spares;
import com.example.hitboxer.view.OnItemClickListener;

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
public class SparesQueryAdapter extends RecyclerView.Adapter {

    private ArrayList<Spares> spares;
    private OnItemClickListener l;

    public SparesQueryAdapter (ArrayList<Spares> spares) {
        this.spares = spares;
    }

    public void setOnItemClickListener(OnItemClickListener l) {
        this.l = l;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        SparesViewHolder holder = new SparesViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_spares_query, null));
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (l == null) return;
                l.onItemClick(SparesQueryAdapter.this, view, holder.getAbsoluteAdapterPosition());
            }
        });
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        SparesViewHolder vh = (SparesViewHolder) holder;
        Spares s = spares.get(position);
        vh.name.setText("名称：" + s.name);
        vh.brand.setText("品牌：" + s.brand);
        vh.model.setText("型号：" + s.model);
        vh.deviceModel.setText("机型：" + s.deviceModel);
        vh.function.setText("用途：" + s.purpose);
        vh.partNo.setText("料号：" + s.partNo);
    }

    @Override
    public int getItemCount() {
        return spares.size();
    }

    class SparesViewHolder extends RecyclerView.ViewHolder {
        TextView name, brand, model, deviceModel, function,partNo;
        public SparesViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.tv_name);
            brand = itemView.findViewById(R.id.tv_brand);
            model = itemView.findViewById(R.id.tv_model);
            deviceModel = itemView.findViewById(R.id.tv_device_model);
            function = itemView.findViewById(R.id.tv_function);
            partNo = itemView.findViewById(R.id.tv_liaohao);
        }
    }
}

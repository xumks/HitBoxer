package com.example.hitboxer.info;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hitboxer.R;
import com.example.hitboxer.view.OnItemClickListener;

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
public abstract class BaseInfoAdapter extends RecyclerView.Adapter {

    private OnItemClickListener l;

    public void setOnItemClickListener(OnItemClickListener l) {
        this.l = l;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        InfoViewHolder holder = new InfoViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_text_018786, null));
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (l == null) return;
                l.onItemClick(BaseInfoAdapter.this, view, holder.getAbsoluteAdapterPosition());
            }
        });
        return holder;
    }


    public static class InfoViewHolder extends RecyclerView.ViewHolder {
        public TextView content;
        public InfoViewHolder(@NonNull View itemView) {
            super(itemView);
            content = itemView.findViewById(R.id.tv_content);
        }
    }
}

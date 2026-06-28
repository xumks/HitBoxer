package com.example.hitboxer.maintenance;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hitboxer.R;
import com.example.hitboxer.model.AdapterData;
import com.example.hitboxer.model.MaintenanceItems;
import com.example.hitboxer.view.OnItemClickListener;
import com.example.hitboxer.view.OnItemHolderClickListener;

import java.util.ArrayList;

/**
 * @Package: com.example.hitboxer.maintenance
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/9
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/9
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public class MaintenanceItemsAdapter extends RecyclerView.Adapter {
    public static final int TYPE_TITLE = 1;
    public static final int TYPE_CONTENT = 2;
    public static final int TYPE_LINE = 3;
    private OnItemClickListener l;
    private OnItemHolderClickListener hl;
    private ArrayList<AdapterData> aData;

    public MaintenanceItemsAdapter (ArrayList<AdapterData> aData) {
        this.aData = aData;
    }

    public void setOnItemClickListener(OnItemClickListener l) {
        this.l = l;
    }

    public void setOnItemHolderClickListener(OnItemHolderClickListener hl) {
        this.hl = hl;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        RecyclerView.ViewHolder vh;
        if (viewType == TYPE_CONTENT) {
            ContentViewHolder holder = new ContentViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_text, null));
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (l == null) return;
                    l.onItemClick(MaintenanceItemsAdapter.this, view, holder.getAbsoluteAdapterPosition());
                }
            });
            vh = holder;
        } else if (viewType == TYPE_TITLE) {
            TitleViewHolder holder = new TitleViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_title, null));
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (hl == null) return;
                    hl.onItemClick(MaintenanceItemsAdapter.this, holder, view, holder.getAbsoluteAdapterPosition());
                }
            });
            vh = holder;
        } else {
            vh = new RecyclerView.ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_line_999, null)) {
            };
        }
       return vh;
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        AdapterData d = aData.get(position);
        if (d.type == TYPE_CONTENT) {
            ((ContentViewHolder)holder).content.setText("    " + ((MaintenanceItems.Items)d.data).content);
        } else if (d.type == TYPE_TITLE){
            ((TitleViewHolder)holder).title.setText(d.title);
            if (d.opened) {
                ((TitleViewHolder)holder).arrow.setRotation(90);
            } else {
                ((TitleViewHolder)holder).arrow.setRotation(0);
            }
        }
    }

    @Override
    public int getItemViewType(int position) {
        return aData.get(position).type;
    }

    @Override
    public int getItemCount() {
        return aData.size();
    }

    class TitleViewHolder extends RecyclerView.ViewHolder {
        TextView title;
        ImageView arrow;
        public TitleViewHolder(@NonNull View itemView) {
            super(itemView);
            title  = itemView.findViewById(R.id.tv_title);
            arrow  = itemView.findViewById(R.id.iv_arrow);

        }
    }

    class ContentViewHolder extends RecyclerView.ViewHolder {
        TextView content;
        public ContentViewHolder(@NonNull View itemView) {
            super(itemView);
            content  = itemView.findViewById(R.id.tv_content);
        }
    }
}

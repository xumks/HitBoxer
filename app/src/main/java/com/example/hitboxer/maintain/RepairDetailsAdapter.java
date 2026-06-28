package com.example.hitboxer.maintain;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.hitboxer.R;
import com.example.hitboxer.model.AdapterData;
import com.example.hitboxer.model.RepairStep;
import com.example.hitboxer.model.SparesConsume;
import com.example.hitboxer.view.OnChildItemClickListener;

import java.util.ArrayList;

/**
 * @Package: com.example.hitboxer.maintain
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/8
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/8
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public class RepairDetailsAdapter extends RecyclerView.Adapter {
    public static final int TYPE_TITLE_1 = 1;
    public static final int TYPE_TITLE_2 = 2;
    public static final int TYPE_SPARES = 3;
    public static final int TYPE_STEP = 4;
    public static final int TYPE_SPARES_TITLE = 5;

    private Context context;
    private OnChildItemClickListener cl;
    private ArrayList<AdapterData> aData;
    private int which;

    public RepairDetailsAdapter (Context context, ArrayList<AdapterData> aData, int which) {
        this.context = context;
        this.aData = aData;
        this.which = which;
    }

    public void setOnChildItemClickListener(OnChildItemClickListener cl) {
        this.cl = cl;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        RecyclerView.ViewHolder vh;
        if (viewType == TYPE_TITLE_1) {
            TitleViewHolder holder = new TitleViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_spares_title, null));
            holder.title.setText("备品消耗：");
            if (which == 1) {
                holder.add.setText("添加备品");
                holder.add.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (cl == null) return;
                        cl.onItemClick(RepairDetailsAdapter.this, view, holder.getAbsoluteAdapterPosition());
                    }
                });
            } else {
                holder.add.setVisibility(View.GONE);
            }
            vh = holder;
        } else if (viewType == TYPE_TITLE_2) {
            TitleViewHolder holder = new TitleViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_spares_title, null));
            holder.title.setText("维修步骤：");
            if (which == 1) {
                holder.add.setText("添加步骤");
                holder.add.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (cl == null) return;
                        cl.onItemClick(RepairDetailsAdapter.this, view, holder.getAbsoluteAdapterPosition());
                    }
                });
            } else {
                holder.add.setVisibility(View.GONE);
            }
            vh = holder;
        } else if (viewType == TYPE_SPARES || viewType == TYPE_SPARES_TITLE) {
            vh = new SparesViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_spares_form, null));
        } else if (viewType == TYPE_STEP) {
            vh = new StepViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_repair_step, null));
        } else {
            vh = new RecyclerView.ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_line_999, null)) {
            };
        }
        return vh;
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        AdapterData d = aData.get(position);
        if (d.type == TYPE_SPARES) {
            ((SparesViewHolder)holder).name.setText(((SparesConsume)d.data).name);
            ((SparesViewHolder)holder).model.setText(((SparesConsume)d.data).model);
            ((SparesViewHolder)holder).count.setText(((SparesConsume)d.data).count + "");
        } else if (d.type == TYPE_STEP) {
            ((StepViewHolder)holder).content.setText(((RepairStep)d.data).content);
            Glide.with(context).load(((RepairStep)d.data).imgPath).into(((StepViewHolder)holder).img);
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
        TextView title, add;
        public TitleViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.tv_title);
            add = itemView.findViewById(R.id.tv_add);
        }
    }

    public static class  SparesViewHolder extends RecyclerView.ViewHolder {
        public TextView name, model, count;
        public SparesViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.tv_name);
            model = itemView.findViewById(R.id.tv_model);
            count = itemView.findViewById(R.id.tv_count);
        }
    }

    class StepViewHolder extends RecyclerView.ViewHolder {
        TextView content;
        ImageView img;
        public StepViewHolder(@NonNull View itemView) {
            super(itemView);
            content = itemView.findViewById(R.id.tv_content);
            img = itemView.findViewById(R.id.iv_img);
        }
    }
}

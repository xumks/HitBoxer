package com.example.hitboxer.maintenance;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Dialog;
import android.content.Context;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hitboxer.R;
import com.example.hitboxer.model.AdapterData;
import com.example.hitboxer.model.MaintenanceItems;
import com.example.hitboxer.view.OnItemHolderClickListener;

import java.util.ArrayList;

/**
 * @Package: com.example.hitboxer.maintenance
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/11
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/11
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public class MaintenanceItemsDialog extends Dialog {
    private TextView vOk;
    private MaintenanceItemsAdapter adapter;
    private ArrayList<AdapterData> aData = new ArrayList<>();
    private ArrayList<MaintenanceItems.Items> month;
    private ArrayList<MaintenanceItems.Items> quarter;
    private ArrayList<MaintenanceItems.Items> half;
    private ArrayList<MaintenanceItems.Items> year;

    public MaintenanceItemsDialog(@NonNull Context context) {
        this(context, R.style.bottom_dialog_no_frame);
    }

    public MaintenanceItemsDialog(@NonNull Context context, int themeResId) {
        super(context, themeResId);
        View layout = LayoutInflater.from(context).inflate(R.layout.dialog_maintenance_item, null);
        setContentView(layout);
        RecyclerView rlView = layout.findViewById(R.id.rl_list);
        rlView.setLayoutManager(new LinearLayoutManager(context));
        adapter = new MaintenanceItemsAdapter(aData);
        rlView.setAdapter(adapter);
        boolean[] finished = {true};
        AnimatorListenerAdapter animListener = new AnimatorListenerAdapter() {
            @Override
            public void onAnimationStart(Animator animation) {
                finished[0] = false;
            }

            @Override
            public void onAnimationCancel(Animator animation) {
                finished[0] = true;
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                finished[0] = true;
            }
        };
        adapter.setOnItemHolderClickListener(new OnItemHolderClickListener() {
            @Override
            public void onItemClick(RecyclerView.Adapter adapter, RecyclerView.ViewHolder holder, View v, int position) {
                AdapterData d = aData.get(position);
                if (d.type != MaintenanceItemsAdapter.TYPE_TITLE) return;
                if (d.opened) {
                    d.opened = false;
                    ((MaintenanceItemsAdapter.TitleViewHolder) holder).arrow.animate().setListener(animListener).rotationBy(-90);
                    final int l = aData.size();
                    int count = 0;
                    while (position + 1 + count < l && aData.get(position + 1 + count).type != MaintenanceItemsAdapter.TYPE_LINE) {
                        count++;
                    }
                    for (int i = 0; i < count; i++) {
                        aData.remove(position + 1);
                    }
                    if (count > 0) {
                        adapter.notifyItemRangeRemoved(position + 1, count);
                    }
                } else {
                    d.opened = true;
                    ((MaintenanceItemsAdapter.TitleViewHolder) holder).arrow.animate().setListener(animListener).rotationBy(90);
                    final int l = ((ArrayList<MaintenanceItems>) d.data).size();
                    if (l == 0) return;
                    ArrayList<AdapterData> data = new ArrayList<>(l);
                    for (int i = 0; i < l; i++) {
                        data.add(new AdapterData(MaintenanceItemsAdapter.TYPE_CONTENT, ((ArrayList<MaintenanceItems>) d.data).get(i)));
                    }
                    aData.addAll(position + 1, data);
                    adapter.notifyItemRangeInserted(position + 1, l);
                }
            }
        });
        vOk = layout.findViewById(R.id.tv_ok);
        getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        getWindow().setGravity(Gravity.BOTTOM);
    }

    public MaintenanceItemsDialog setData(ArrayList<MaintenanceItems.Items> month, ArrayList<MaintenanceItems.Items> quarter,
                                          ArrayList<MaintenanceItems.Items> half, ArrayList<MaintenanceItems.Items> year) {
        aData.clear();
        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_TITLE, "月保养", month, true));
        for (MaintenanceItems.Items i : month) {
            aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_CONTENT, i));
        }
        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_LINE, null));
        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_TITLE, "季度保养", quarter, true));
        for (MaintenanceItems.Items i : quarter) {
            aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_CONTENT, i));
        }
        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_LINE, null));
        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_TITLE, "半年保养", half, true));
        for (MaintenanceItems.Items i : half) {
            aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_CONTENT, i));
        }
        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_LINE, null));
        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_TITLE, "一年保养", year, true));
        for (MaintenanceItems.Items i : year) {
            aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_CONTENT, i));
        }
        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_LINE, null));
        adapter.notifyDataSetChanged();
        return this;
    }

    public void setOkListener (View.OnClickListener l) {
        vOk.setOnClickListener(l);
    }
}

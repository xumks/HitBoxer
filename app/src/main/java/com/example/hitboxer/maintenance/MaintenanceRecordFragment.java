package com.example.hitboxer.maintenance;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hitboxer.AsyncTask;
import com.example.hitboxer.BoxApp;
import com.example.hitboxer.BoxFragment;
import com.example.hitboxer.R;
import com.example.hitboxer.model.MaintenanceRecord;
import com.example.hitboxer.model.db.BoxDatabase;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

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
public class MaintenanceRecordFragment extends BoxFragment {
    private SmartRefreshLayout refreshLayout;
    private MaintenanceRecordAdapter adapter;
    private ArrayList<MaintenanceRecord> records = new ArrayList<>();
    private AtomicInteger page = new AtomicInteger();
    private String deviceNo;

    public MaintenanceRecordFragment(String deviceNo) {
        this.deviceNo = deviceNo;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        refreshLayout = (SmartRefreshLayout) inflater.inflate(R.layout.layout_refresh_load, container, false);
        refreshLayout.setOnRefreshListener(new OnRefreshListener() {
            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                page.set(0);
                loadData();
            }
        });
        refreshLayout.setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                loadData();
            }
        });
        RecyclerView rlView = refreshLayout.findViewById(R.id.rl_list);
        rlView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new MaintenanceRecordAdapter(records);
        rlView.setAdapter(adapter);
        refreshLayout.autoRefresh();
        return refreshLayout;
    }

    @Override
    protected void reload() {

    }

    private void loadData() {
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                List<MaintenanceRecord> i = new ArrayList<>();
                if (TextUtils.isEmpty(deviceNo)) {
                    i.addAll(BoxDatabase.getInstance(BoxApp.thisApp).getMaintenanceRecordDao().getMaintenanceRecords(page.getAndAdd(1) * 20, 20));
                } else {
                    i.addAll(BoxDatabase.getInstance(BoxApp.thisApp).getMaintenanceRecordDao().getMaintenanceRecords(deviceNo, page.getAndAdd(1) * 20, 20));
                }
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        if (page.get() == 1) {
                            refreshLayout.finishRefresh();
                            records.clear();
                            records.addAll(i);
                            adapter.notifyDataSetChanged();
                        } else if (i.isEmpty()) {
                            refreshLayout.finishLoadMoreWithNoMoreData();
                        } else {
                            refreshLayout.finishLoadMore();
                            records.addAll(i);
                            adapter.notifyDataSetChanged();
                        }
                    }
                });
            }
        });

    }
}

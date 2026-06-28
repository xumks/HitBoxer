package com.example.hitboxer.maintain;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hitboxer.AsyncTask;
import com.example.hitboxer.BoxApp;
import com.example.hitboxer.BoxFragment;
import com.example.hitboxer.R;
import com.example.hitboxer.model.DeviceFault;
import com.example.hitboxer.model.DeviceInfo;
import com.example.hitboxer.model.db.BoxDatabase;
import com.example.hitboxer.util.ViewUtil;
import com.example.hitboxer.view.OnItemClickListener;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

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
public class FaultHandlingFragment extends BoxFragment {
    private SmartRefreshLayout refreshLayout;
    private FaultHandlingAdapter adapter;
    private ArrayList<DeviceFault> faults = new ArrayList<>();
    private AtomicInteger page = new AtomicInteger();
    private ActivityResultLauncher<Intent> launcher;
    private String deviceNo = "";
    private int which;

    public FaultHandlingFragment (int which) {
        this.which = which;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        launcher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
            @Override
            public void onActivityResult(ActivityResult result) {
                if (result.getResultCode() != Activity.RESULT_OK) return;
                final int p = result.getData().getIntExtra("position", 0);
                faults.remove(p);
                adapter.notifyItemRemoved(p);
            }
        });
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        launcher.unregister();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (getArguments() != null) {
            deviceNo = getArguments().getString("deviceNo");
        }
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
        adapter = new FaultHandlingAdapter(faults);
        rlView.setAdapter(adapter);
        adapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                if (ViewUtil.isFastDoubleClick()) return;
                launcher.launch(new Intent(getContext(), RepairDetailsActivity.class).putExtra("device", faults.get(position))
                        .putExtra("which", which).putExtra("position", position));
            }
        });
        refreshLayout.autoRefresh();
        return refreshLayout;
    }

    @Override
    protected void reload() {

    }

    private void loadData () {
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                List<DeviceFault> i = new ArrayList<>();
                if (which == 1) {//待处理
                     i.addAll(BoxDatabase.getInstance(BoxApp.thisApp).getDeviceFaultDao().getFaultyDevice(page.getAndAdd(1) * 20, 20));
                } else if (which  == 2){//已完成
                    i.addAll(BoxDatabase.getInstance(BoxApp.thisApp).getDeviceFaultDao().getFaultyDeviceFinished(page.getAndAdd(1) * 20, 20));
                } else if (which == 3) {
                    i.addAll(BoxDatabase.getInstance(BoxApp.thisApp).getDeviceFaultDao().getFaultyDeviceFinished(deviceNo, page.getAndAdd(1) * 20, 20));
                }
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        if (page.get() == 1) {
                            refreshLayout.finishRefresh();
                            faults.clear();
                            faults.addAll(i);
                            adapter.notifyDataSetChanged();
                        } else if (i.isEmpty()) {
                            refreshLayout.finishLoadMoreWithNoMoreData();
                        } else {
                            refreshLayout.finishLoadMore();
                            faults.addAll(i);
                            adapter.notifyDataSetChanged();
                        }
                    }
                });
            }
        });
    }
}

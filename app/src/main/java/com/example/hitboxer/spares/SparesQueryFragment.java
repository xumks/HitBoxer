package com.example.hitboxer.spares;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hitboxer.AsyncTask;
import com.example.hitboxer.BoxApp;
import com.example.hitboxer.BoxFragment;
import com.example.hitboxer.R;
import com.example.hitboxer.model.Spares;
import com.example.hitboxer.model.SparesConsume;
import com.example.hitboxer.model.db.BoxDatabase;
import com.example.hitboxer.util.ViewUtil;
import com.example.hitboxer.view.GlideEngine;
import com.example.hitboxer.view.LoadDialog;
import com.example.hitboxer.view.OnItemClickListener;
import com.luck.picture.lib.basic.PictureSelector;
import com.luck.picture.lib.entity.LocalMedia;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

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
public class SparesQueryFragment extends BoxFragment {
    private SmartRefreshLayout refreshLayout;
    private SparesQueryAdapter adapter;
    private ArrayList<Spares> spares = new ArrayList<>();
    private AtomicInteger page = new AtomicInteger();
    private String keys = "";

    private String deviceId;
    public SparesQueryFragment (String deviceId) {
        this.deviceId = deviceId;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View layout = inflater.inflate(R.layout.layout_search_refresh_load, container, false);
        EditText eKey = layout.findViewById(R.id.et_key);
        ImageView vSearch = layout.findViewById(R.id.iv_search);
        eKey.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (eKey.getText().toString().trim().isEmpty() || i != EditorInfo.IME_ACTION_SEARCH) return true;
                keys = eKey.getText().toString().trim();
                refreshLayout.autoRefresh();
                return true;
            }
        });
        vSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (ViewUtil.isFastDoubleClick() || eKey.getText().toString().trim().isEmpty())return;
                keys = eKey.getText().toString().trim();
                refreshLayout.autoRefresh();
            }
        });
        refreshLayout = layout.findViewById(R.id.refresh);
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
        RecyclerView rlView = layout.findViewById(R.id.rl_list);
        rlView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new SparesQueryAdapter(spares);
        rlView.setAdapter(adapter);
        adapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                if (ViewUtil.isFastDoubleClick()) return;

                LocalMedia media = new LocalMedia();
                media.setPath(spares.get(position).img);
                ArrayList<LocalMedia> m = new ArrayList<>(1);
                m.add(media);
                PictureSelector.create(getActivity())
                        .openPreview()
                        .setImageEngine(GlideEngine.createGlideEngine())
                        .startActivityPreview(0, false, m);
            }
        });
        refreshLayout.autoRefresh();
        return layout;
    }

    @Override
    protected void reload() {

    }

    private void loadData () {
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                List<Spares> s = new ArrayList<>();
                if (deviceId.equals("0")) {
                    s.addAll(BoxDatabase.getInstance(BoxApp.thisApp).getSparesDao().getSpares(keys, page.getAndAdd(1) * 20, 20));
                } else {
                    s.addAll(BoxDatabase.getInstance(BoxApp.thisApp).getSparesDao().getSpares(deviceId, page.getAndAdd(1) * 20, 20));
                }
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        if (page.get() == 1) {
                            refreshLayout.finishRefresh();
                            spares.clear();
                            spares.addAll(s);
                            adapter.notifyDataSetChanged();
                        } else if (s.isEmpty()) {
                            refreshLayout.finishLoadMoreWithNoMoreData();
                        } else {
                            refreshLayout.finishLoadMore();
                            spares.addAll(s);
                            adapter.notifyDataSetChanged();
                        }
                    }
                });
            }
        });
    }
}

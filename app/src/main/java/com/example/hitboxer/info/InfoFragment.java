package com.example.hitboxer.info;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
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
import com.example.hitboxer.model.DeviceInfo;
import com.example.hitboxer.model.db.BoxDatabase;
import com.example.hitboxer.util.ViewUtil;
import com.example.hitboxer.view.OnItemClickListener;
import com.example.hitboxer.view.OnItemLongClickListener;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @Package: com.example.hitboxer.info
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/5
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/5
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public class InfoFragment extends BoxFragment {
    private SmartRefreshLayout refreshLayout;
    private InfoAdapter adapter;
    private ArrayList<DeviceInfo> infos = new ArrayList<>();
    private AtomicInteger page = new AtomicInteger();
    private ActivityResultLauncher<Intent> launcher;
    private String keys = "";

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        launcher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
            @Override
            public void onActivityResult(ActivityResult result) {
                if (result.getResultCode() != Activity.RESULT_OK) return;
                refreshLayout.autoRefresh();
            }
        });
    }
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View layout = inflater.inflate(R.layout.fragment_info, container, false);
        ((TextView)layout.findViewById(R.id.tv_title)).setText("设备资料");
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
            public void onClick(View view) {// || eKey.getText().toString().trim().isEmpty()
                if (ViewUtil.isFastDoubleClick())return;
                keys = eKey.getText().toString().trim();
                refreshLayout.autoRefresh();
                eKey.clearFocus();
            }
        });
        refreshLayout = layout.findViewById(R.id.refresh);
        refreshLayout.setOnRefreshListener(new OnRefreshListener() {
            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                page.set(0);
                if(eKey.getText().length()==0){keys = "";}
                eKey.setText(null);
                reload();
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
        adapter = new InfoAdapter(infos);
        rlView.setAdapter(adapter);
        adapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                launcher.launch(new Intent(getContext(), DeviceDetailActivity.class).putExtra("device", infos.get(position)));
            }
        });

        adapter.setOnItemLongClickListener(new OnItemLongClickListener() {
            @Override
            public void onItemLongClick(RecyclerView.Adapter adapter, View v, int position) {
                //Toast.makeText(getContext(),"点击了"+infos.get(position).number, Toast.LENGTH_SHORT).show();
                new AlertDialog.Builder(getContext())
                        .setTitle("设备删除")
                        .setMessage("删除此设备会删除与此设备关联的故障、保养、消耗的备品")
                        .setPositiveButton("确定", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int whichButton) {
                                Toast.makeText(getContext(),"您已删除"+infos.get(position).number, Toast.LENGTH_SHORT).show();
                                deleData(infos.get(position).number);
                                reload();
                            }
                        })
                        .setNegativeButton("取消", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int whichButton) {
                                //取消按钮事件
                                dialog.dismiss();
                            }
                        })
                        .show();
            }
        });


        layout.findViewById(R.id.btn_add).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                NewInfoDialog dialog = new NewInfoDialog(view.getContext());
                dialog.setMaintenance(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                        startActivity(new Intent(getContext(), BaseInfoPreserveActivity.class));
                    }
                });
                dialog.setImport(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                        startActivity(new Intent(getContext(), ImportNewDeviceActivity.class));
                    }
                });
                dialog.show();
            }
        });
        reload();
        return layout;
    }
    @Override
    protected void reload() {
        loadData();
        refreshLayout.autoRefresh();
    }
    private void loadData() {
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                List<DeviceInfo> i = BoxDatabase.getInstance(BoxApp.thisApp).getDeviceInfoDao().getDeviceInfos(keys,page.getAndAdd(1) * 20, 20);
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        if (page.get() == 1) {
                            refreshLayout.finishRefresh();
                            infos.clear();
                            infos.addAll(i);
                            adapter.notifyDataSetChanged();
                        } else if (i.isEmpty()) {
                            refreshLayout.finishLoadMoreWithNoMoreData();
                        } else {
                            refreshLayout.finishLoadMore();
                            infos.addAll(i);
                            adapter.notifyDataSetChanged();

                        }
                    }
                });

            }
        });
    }
    @Override
    public void onDestroy() {
        super.onDestroy();
        launcher.unregister();
    }


    private void deleData(String number1) {
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                int i = BoxDatabase.getInstance(BoxApp.thisApp).getDeviceInfoDao().deleDeviceInfo(number1);


            }
        });
    }
}

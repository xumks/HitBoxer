package com.example.hitboxer.maintenance;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hitboxer.AsyncTask;
import com.example.hitboxer.BoxApp;
import com.example.hitboxer.BoxFragment;
import com.example.hitboxer.R;
import com.example.hitboxer.model.DeviceInfo;
import com.example.hitboxer.model.MaintenanceItems;
import com.example.hitboxer.model.MaintenancePlan;
import com.example.hitboxer.model.MaintenanceRecord;
import com.example.hitboxer.model.db.BoxDatabase;
import com.example.hitboxer.util.DateUtil;
import com.example.hitboxer.util.ViewUtil;
import com.example.hitboxer.view.LoadDialog;
import com.example.hitboxer.view.OnItemClickListener;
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
public class MaintenancePlanFragment extends BoxFragment {
    private LoadDialog loadDialog;
    private SmartRefreshLayout refreshLayout;
    private MaintenancePlanAdapter adapter;
    private ArrayList<MaintenancePlan> plans = new ArrayList<>();
    private AtomicInteger page = new AtomicInteger();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View layout = inflater.inflate(R.layout.fragment_base_info, container, false);
        loadDialog = new LoadDialog(getContext());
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
        adapter = new MaintenancePlanAdapter(plans);
        rlView.setAdapter(adapter);
        adapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                if (ViewUtil.isFastDoubleClick()) return;
                loadItems(plans.get(position));
            }
        });
        layout.findViewById(R.id.btn_add).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (ViewUtil.isFastDoubleClick()) return;
                NewPlanDialog dialog = new NewPlanDialog(view.getContext());
                dialog.setOnOkListener(new NewPlanDialog.OnOkListener() {
                    @Override
                    public void onOk(DeviceInfo device) {
                        dialog.dismiss();
                        addPlans(device.number, device.model);
                    }
                });
                dialog.show();
            }
        });
        refreshLayout.autoRefresh();
        return layout;
    }

    @Override
    protected void reload() {

    }

    private void loadData() {
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                final long curTime = System.currentTimeMillis();
                List<MaintenancePlan> m = BoxDatabase.getInstance(BoxApp.thisApp).getMaintenancePlanDao()
                        .getMaintenancePlans(curTime, page.getAndAdd(1) * 20, 20);
                for (MaintenancePlan p : m) {
                    if (p.planTimeYear > 0 && p.planTimeYear - curTime < 2592000000L) {
                        p.type = "保养类型：一年保养";
                        p.planTime = "计划时间：" + DateUtil.getDateLine(p.planTimeYear);
                    } else if (p.planTimeHalf > 0 && p.planTimeHalf - curTime < 2592000000L) {
                        p.type = "保养类型：半年保养";
                        p.planTime = "计划时间：" + DateUtil.getDateLine(p.planTimeHalf);
                    } else if (p.planTimeQuarter > 0 && p.planTimeQuarter - curTime < 2592000000L) {
                        p.type = "保养类型：季度保养";
                        p.planTime = "计划时间：" + DateUtil.getDateLine(p.planTimeQuarter);
                    } else if (p.planTimeMonth > 0 && p.planTimeMonth - curTime < 2592000000L) {
                        p.type = "保养类型：月保养";
                        p.planTime = "计划时间：" + DateUtil.getDateLine(p.planTimeMonth);
                    }
                }
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        if (page.get() == 1) {
                            refreshLayout.finishRefresh();
                            plans.clear();
                            plans.addAll(m);
                            adapter.notifyDataSetChanged();
                        } else if (m.isEmpty()) {
                            refreshLayout.finishLoadMoreWithNoMoreData();
                        } else {
                            refreshLayout.finishLoadMore();
                            plans.addAll(m);
                            adapter.notifyDataSetChanged();
                        }
                    }
                });
            }
        });
    }

    private void addPlans(String deviceNo, String model) {
        loadDialog.show();
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                MaintenanceItems maintenance = BoxDatabase.getInstance(BoxApp.thisApp).getMaintenanceItemsDao().getMaintenance(model);
                final int n = BoxDatabase.getInstance(BoxApp.thisApp).getMaintenancePlanDao().hasPlan(deviceNo);
                if (maintenance == null || maintenance.items.size() == 0) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        @Override
                        public void run() {
                            loadDialog.dismiss();
                            Toast.makeText(BoxApp.thisApp, "请先创建设备型号为" + model + "的保养项目", Toast.LENGTH_LONG).show();
                        }
                    });
                    return;
                }
                if (n > 0) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        @Override
                        public void run() {
                            loadDialog.dismiss();
                            Toast.makeText(BoxApp.thisApp, "保养计划已存在", Toast.LENGTH_SHORT).show();
                        }
                    });
                    return;
                }
                MaintenancePlan plan = new MaintenancePlan();
                plan.deviceNo = deviceNo;
                plan.deviceModel = model;
                boolean hasMonth = false;
                boolean hasQuarter = false;
                boolean hasHalf = false;
                boolean hasYear = false;
                for (MaintenanceItems.Items i : maintenance.items) {
                    if (i.type == 1) {
                        hasMonth = true;
                    } else if (i.type == 2) {
                        hasQuarter = true;
                    } else if (i.type == 3) {
                        hasHalf = true;
                    } else if (i.type == 4) {
                        hasYear = true;
                    }
                }
                if (hasMonth) {
                    plan.planTimeMonth = System.currentTimeMillis() + 2592000000L; //一个月
                }
                if (hasQuarter) {
                    plan.planTimeQuarter = System.currentTimeMillis() + 7776000000L;//一个季度
                }
                if (hasHalf) {
                    plan.planTimeHalf = System.currentTimeMillis() + 15552000000L;//半年
                }
                if (hasYear) {
                    plan.planTimeYear = System.currentTimeMillis() + 31104000000L;//一年
                }
                BoxDatabase.getInstance(BoxApp.thisApp).getMaintenancePlanDao().insertPlans(plan);
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        loadDialog.dismiss();
                        Toast.makeText(BoxApp.thisApp, "新建成功", Toast.LENGTH_SHORT).show();
                        if (plan.planTimeMonth > 0 && plan.planTimeMonth - System.currentTimeMillis() < 2592000000L) {
                            plans.add(plan);
                            adapter.notifyItemInserted(plans.size() - 1);
                        }
                    }
                });
            }
        });
    }

    private void loadItems(MaintenancePlan plan) {
        loadDialog.show();
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                MaintenanceItems maintenance = BoxDatabase.getInstance(BoxApp.thisApp).getMaintenanceItemsDao().getMaintenance(plan.deviceModel);
                ArrayList<MaintenanceItems.Items> month = new ArrayList<>();
                ArrayList<MaintenanceItems.Items> quarter = new ArrayList<>();
                ArrayList<MaintenanceItems.Items> half = new ArrayList<>();
                ArrayList<MaintenanceItems.Items> year = new ArrayList<>();
                if (maintenance != null) {
                    for (MaintenanceItems.Items i : maintenance.items) {
                        if (i.type == 1) {
                            month.add(i);
                        } else if (i.type == 2) {
                            quarter.add(i);
                        } else if (i.type == 3) {
                            half.add(i);
                        } else if (i.type == 4) {
                            year.add(i);
                        }
                    }
                }
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        loadDialog.dismiss();
                        MaintenanceItemsDialog dialog = new MaintenanceItemsDialog(getContext());
                        dialog.setOkListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                if (ViewUtil.isFastDoubleClick()) return;
                                dialog.dismiss();
                                loadDialog.show();
                                AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
                                    @Override
                                    public void run() {
                                        MaintenanceRecord record = new MaintenanceRecord();
                                        record.deviceNo = plan.deviceNo;
                                        record.deviceModel = plan.deviceModel;
                                        record.planTimeMonth = plan.planTimeMonth;
                                        record.planTimeQuarter = plan.planTimeQuarter;
                                        record.planTimeHalf = plan.planTimeHalf;
                                        record.planTimeYear = plan.planTimeYear;
                                        record.finishedTime = System.currentTimeMillis();
                                        record.finishDate = DateUtil.getDateLine(record.finishedTime);
                                        if (record.planTimeMonth > 0) {
                                            plan.planTimeMonth = record.finishedTime + 2592000000L; //一个月
                                        }
                                        if (record.planTimeQuarter > 0) {
                                            plan.planTimeQuarter = record.finishedTime + 7776000000L;//一个季度
                                        }
                                        if (record.planTimeHalf > 0) {
                                            plan.planTimeHalf = record.finishedTime + 15552000000L;//半年
                                        }
                                        if (record.planTimeYear > 0) {
                                            plan.planTimeYear = record.finishedTime + 31104000000L;//一年
                                        }
                                        BoxDatabase.getInstance(BoxApp.thisApp).getMaintenanceRecordDao().insertRecords(record);
                                        BoxDatabase.getInstance(BoxApp.thisApp).getMaintenancePlanDao().insertPlans(plan);
                                        new Handler(Looper.getMainLooper()).post(new Runnable() {
                                            @Override
                                            public void run() {
                                                loadDialog.dismiss();
                                                Toast.makeText(BoxApp.thisApp, "保养完成", Toast.LENGTH_SHORT).show();
                                            }
                                        });
                                    }
                                });
                            }
                        });
                        dialog.show();
                        dialog.setData(month, quarter, half, year);
                    }
                });
            }
        });
    }
}

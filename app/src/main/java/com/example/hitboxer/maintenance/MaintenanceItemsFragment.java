package com.example.hitboxer.maintenance;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hitboxer.AsyncTask;
import com.example.hitboxer.BoxApp;
import com.example.hitboxer.BoxFragment;
import com.example.hitboxer.R;
import com.example.hitboxer.info.BaseInfoAdapter;
import com.example.hitboxer.model.AdapterData;
import com.example.hitboxer.model.DeviceInfo;
import com.example.hitboxer.model.MaintenanceItems;
import com.example.hitboxer.model.MaintenancePlan;
import com.example.hitboxer.model.db.BoxDatabase;
import com.example.hitboxer.util.ViewUtil;
import com.example.hitboxer.view.LoadDialog;
import com.example.hitboxer.view.OnItemClickListener;
import com.example.hitboxer.view.OnItemHolderClickListener;
import com.example.hitboxer.view.TipDialog;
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
 * @CreateDate: 2023/7/9
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/9
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public class MaintenanceItemsFragment extends BoxFragment {
    private LoadDialog loadDialog;
    private MaintenanceItemsAdapter adapter;
    private ArrayList<AdapterData> aData = new ArrayList<>();
    private ArrayList<MaintenanceItems.Items> month = new ArrayList<>();
    private ArrayList<MaintenanceItems.Items> quarter = new ArrayList<>();
    private ArrayList<MaintenanceItems.Items> half = new ArrayList<>();
    private ArrayList<MaintenanceItems.Items> year = new ArrayList<>();
    private DeviceInfo device;
    private MaintenanceItems maintenance;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        loadDialog = new LoadDialog(getContext());
        View layout = inflater.inflate(R.layout.fragment_maintenance_items, container, false);
        TextView model = layout.findViewById(R.id.tv_model);
        model.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (ViewUtil.isFastDoubleClick()) return;
                ArrayList<DeviceInfo> infos = new ArrayList<>();
                PopupWindow[] window = {null};
                OnItemClickListener l = new OnItemClickListener() {
                    @Override
                    public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                        window[0].dismiss();
                        device = infos.get(position);
                        model.setText(device.model);
                        loadItems(device.model);
                    }
                };
                window[0] = createWindow(getContext(), new DeviceModelAdapter(infos), infos, model.getWidth(), 900, l);
                window[0].showAsDropDown(model, 0, 20);
            }
        });
        RecyclerView rlView = layout.findViewById(R.id.rl_list);
        rlView.setLayoutManager(new LinearLayoutManager(getContext()));
        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_TITLE, "月保养", month, false));
        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_LINE, null));
        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_TITLE, "季度保养", quarter, false));
        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_LINE, null));
        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_TITLE, "半年保养", half, false));
        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_LINE, null));
        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_TITLE, "一年保养", year, false));
        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_LINE, null));
        adapter = new MaintenanceItemsAdapter(aData);
        rlView.setAdapter(adapter);
        adapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                AdapterData d = aData.get(position);
                if (d.type != MaintenanceItemsAdapter.TYPE_CONTENT) return;
                TipDialog dialog = new TipDialog(getContext()).setContent("确定删除此保养项目？");
                dialog.setOkListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                        MaintenanceItems.Items i = (MaintenanceItems.Items) aData.get(position).data;
                        maintenance.items.remove(i);
                        if (i.type == 1) {
                            month.remove(i);
                        } else if (i.type == 2) {
                            quarter.remove(i);
                        } else if (i.type == 3) {
                            half.remove(i);
                        } else if (i.type == 4) {
                            year.remove(i);
                        }
                        aData.remove(position);
                        adapter.notifyItemRemoved(position);
                        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
                            @Override
                            public void run() {
                                BoxDatabase.getInstance(BoxApp.thisApp).getMaintenanceItemsDao().insertMaintenance(maintenance);
                            }
                        });
                    }
                });
                dialog.show();
            }
        });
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
        layout.findViewById(R.id.btn_add).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (ViewUtil.isFastDoubleClick()) return;
                if (device == null) {
                    Toast.makeText(BoxApp.thisApp, "请选择一个设备型号", Toast.LENGTH_SHORT).show();
                    return;
                }
                NewMaintenanceItemDialog dialog = new NewMaintenanceItemDialog(view.getContext());
                dialog.setOnOkListener(new NewMaintenanceItemDialog.OnOkListener() {
                    @Override
                    public void onOk(int type, String content) {
                        dialog.dismiss();
                        loadDialog.show();
                        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
                            @Override
                            public void run() {
                                if (maintenance == null) {
                                    maintenance = new MaintenanceItems();
                                    maintenance.model = device.model;
                                }
                                maintenance.items.add(new MaintenanceItems.Items(type, content));
                                List<MaintenancePlan> plans = BoxDatabase.getInstance(BoxApp.thisApp).getMaintenancePlanDao().getMaintenancePlans(device.model);
                                for (MaintenancePlan p : plans) {
                                    if (p.planTimeMonth == 0 && type == 1) {
                                        p.planTimeMonth = System.currentTimeMillis() + 2592000000L; //一个月
                                        BoxDatabase.getInstance(BoxApp.thisApp).getMaintenancePlanDao().insertPlans(p); //更新已创建的保养计划
                                    } else if (p.planTimeQuarter == 0 && type == 2) {
                                        p.planTimeQuarter = System.currentTimeMillis() + 7776000000L;//一个季度
                                        BoxDatabase.getInstance(BoxApp.thisApp).getMaintenancePlanDao().insertPlans(p); //更新已创建的保养计划
                                    } else if (p.planTimeHalf == 0 && type == 3) {
                                        p.planTimeHalf = System.currentTimeMillis() + 15552000000L;//半年
                                        BoxDatabase.getInstance(BoxApp.thisApp).getMaintenancePlanDao().insertPlans(p); //更新已创建的保养计划
                                    } else if (p.planTimeYear == 0 && type == 4) {
                                        p.planTimeYear = System.currentTimeMillis() + 31104000000L;//一年
                                        BoxDatabase.getInstance(BoxApp.thisApp).getMaintenancePlanDao().insertPlans(p); //更新已创建的保养计划
                                    }
                                }
                                BoxDatabase.getInstance(BoxApp.thisApp).getMaintenanceItemsDao().insertMaintenance(maintenance);  //添加保养项目
                                maintenance = BoxDatabase.getInstance(BoxApp.thisApp).getMaintenanceItemsDao().getMaintenance(device.model);
                                new Handler(Looper.getMainLooper()).post(new Runnable() {
                                    @Override
                                    public void run() {
                                        month.clear();
                                        quarter.clear();
                                        half.clear();
                                        year.clear();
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
                                        aData.clear();
                                        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_TITLE, "月保养", month, false));
                                        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_LINE, null));
                                        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_TITLE, "季度保养", quarter, false));
                                        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_LINE, null));
                                        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_TITLE, "半年保养", half, false));
                                        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_LINE, null));
                                        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_TITLE, "一年保养", year, false));
                                        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_LINE, null));
                                        loadDialog.dismiss();
                                        adapter.notifyDataSetChanged();
                                    }
                                });

                            }
                        });
                    }
                });
                dialog.show();
            }
        });
        return layout;
    }

    @Override
    protected void reload() {

    }

    public static PopupWindow createWindow(Context context, BaseInfoAdapter adapter, ArrayList<DeviceInfo> infos, int width, int height, OnItemClickListener l) {
        AtomicInteger page = new AtomicInteger();
        View layout = LayoutInflater.from(context).inflate(R.layout.layout_refresh_load, null);
        SmartRefreshLayout refreshLayout = layout.findViewById(R.id.refresh);
        refreshLayout.setOnRefreshListener(new OnRefreshListener() {
            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                page.set(0);
                loadDevices(refreshLayout, adapter, infos, page);
            }
        });
        refreshLayout.setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                loadDevices(refreshLayout, adapter, infos, page);
            }
        });
        RecyclerView rlView = layout.findViewById(R.id.rl_list);
        rlView.setLayoutManager(new LinearLayoutManager(context));
        rlView.setAdapter(adapter);
        PopupWindow window = new PopupWindow(layout, width, height);
        window.setBackgroundDrawable(context.getResources().getDrawable(R.drawable.rec_corner_3_fff, null));
        window.setElevation(10);
        window.setOutsideTouchable(true);
        adapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                l.onItemClick(adapter, v, position);
            }
        });
        refreshLayout.autoRefresh();
        return window;
    }

    public static void loadDevices(RefreshLayout refreshLayout, BaseInfoAdapter adapter, ArrayList<DeviceInfo> infos, AtomicInteger page) {
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                List<DeviceInfo> i = BoxDatabase.getInstance(BoxApp.thisApp).getDeviceInfoDao().getDeviceInfos(page.getAndAdd(1) * 20, 20);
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

    private void loadItems(String model) {
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                maintenance = BoxDatabase.getInstance(BoxApp.thisApp).getMaintenanceItemsDao().getMaintenance(model);
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        month.clear();
                        quarter.clear();
                        half.clear();
                        year.clear();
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
                        aData.clear();
                        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_TITLE, "月保养", month, false));
                        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_LINE, null));
                        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_TITLE, "季度保养", quarter, false));
                        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_LINE, null));
                        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_TITLE, "半年保养", half, false));
                        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_LINE, null));
                        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_TITLE, "一年保养", year, false));
                        aData.add(new AdapterData(MaintenanceItemsAdapter.TYPE_LINE, null));
                        adapter.notifyDataSetChanged();
                    }
                });
            }
        });
    }
}

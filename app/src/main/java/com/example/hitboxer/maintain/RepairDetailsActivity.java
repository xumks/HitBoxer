package com.example.hitboxer.maintain;

import static com.example.hitboxer.maintain.RepairDetailsAdapter.TYPE_TITLE_1;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.disklrucache.DiskLruCache;
import com.example.hitboxer.AsyncTask;
import com.example.hitboxer.BoxActivity;
import com.example.hitboxer.BoxApp;
import com.example.hitboxer.R;
import com.example.hitboxer.model.AdapterData;
import com.example.hitboxer.model.DeviceFault;
import com.example.hitboxer.model.DeviceInfo;
import com.example.hitboxer.model.RepairStep;
import com.example.hitboxer.model.SparesConsume;
import com.example.hitboxer.model.db.BoxDatabase;
import com.example.hitboxer.spares.NewSparesConsumeDialog;
import com.example.hitboxer.util.DateUtil;
import com.example.hitboxer.util.ViewUtil;
import com.example.hitboxer.view.LoadDialog;
import com.example.hitboxer.view.OnChildItemClickListener;

import java.util.ArrayList;
import java.util.List;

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
public class RepairDetailsActivity extends BoxActivity {
    private LoadDialog loadDialog;
    private RepairDetailsAdapter adapter;
    private ArrayList<AdapterData> aData = new ArrayList<>();
    private DeviceFault fault;

    @Override
    protected int getLayoutId() {
        return R.layout.activity_repair_details;
    }

    @Override
    protected void initView() {
        ((TextView) findViewById(R.id.tv_title)).setText("维修单详情");
        findViewById(R.id.iv_back).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
        loadDialog = new LoadDialog(this);
        DeviceFault fault  = getIntent().getParcelableExtra("device");
        //这里不确定怎么关联的设备ID
        final int which = getIntent().getIntExtra("which", 0);
        this.fault = fault;
        ((TextView) findViewById(R.id.tv_no)).setText(fault.number);
        ((TextView) findViewById(R.id.tv_brand)).setText(fault.brand);
        ((TextView) findViewById(R.id.tv_model)).setText(fault.model);
        ((TextView) findViewById(R.id.tv_repair_date)).setText(fault.repairDate);
        ((TextView) findViewById(R.id.tv_finish_date)).setText(fault.finishDate);
        ((TextView) findViewById(R.id.tv_fault)).setText(fault.fault);
        if (fault.faultyStatus == 1) {
            ((TextView) findViewById(R.id.tv_status)).setText("待处理");
        } else if (fault.faultyStatus == 2) {
            ((TextView) findViewById(R.id.tv_status)).setText("已完成");
        }
        RecyclerView rlView = findViewById(R.id.rl_list);
        rlView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new RepairDetailsAdapter(this, aData, which);
        rlView.setAdapter(adapter);
        if (which != 1) {
            findViewById(R.id.ll_board).setVisibility(View.GONE);
            return;
        }
        adapter.setOnChildItemClickListener(new OnChildItemClickListener() {
            @Override
            public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                if (aData.get(position).type == TYPE_TITLE_1) {
                    //添加备品  这里的fault.id并不是设备的ID，这里是唯一写入消耗品数据库的地方 修改2
                    NewSparesConsumeDialog dialog = new NewSparesConsumeDialog(RepairDetailsActivity.this,fault.deviceId1,fault.id,fault.model);
                    dialog.setOnOkListener(new NewSparesConsumeDialog.OnOkListener() {
                        @Override
                        public void onOk(SparesConsume consume) {
                            dialog.dismiss();
                            addConsume(consume);
                        }
                    });
                    dialog.show();
                } else if (aData.get(position).type == RepairDetailsAdapter.TYPE_TITLE_2) {
                    //添加维修步骤
                    NewStepDialog dialog = new NewStepDialog(RepairDetailsActivity.this);
                    dialog.setOnOkListener(new NewStepDialog.OnOkListener() {
                        @Override
                        public void onOk(String content, String imgPath) {
                            if (ViewUtil.isFastDoubleClick()) return;
                            dialog.dismiss();
                            addStep(content, imgPath);
                        }
                    });
                    dialog.show();
                }

            }
        });
        findViewById(R.id.tv_ok).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (ViewUtil.isFastDoubleClick()) return;
                loadDialog.show();
                AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
                    @Override
                    public void run() {
                        fault.faultyStatus = 2;
                        fault.finishDate = DateUtil.getDateLine(System.currentTimeMillis());
                        //维修完成
                        BoxDatabase.getInstance(BoxApp.thisApp).getDeviceFaultDao().insertDeviceFault(fault);
                        new Handler(Looper.getMainLooper()).post(new Runnable() {
                            @Override
                            public void run() {
                                loadDialog.dismiss();
                                Toast.makeText(BoxApp.thisApp, "成功提交", Toast.LENGTH_SHORT).show();
                            }
                        });
                    }
                });
            }
        });
        findViewById(R.id.tv_cancel).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (ViewUtil.isFastDoubleClick()) return;
                deleteRepair();
            }
        });
    }

    @Override
    protected void initData() {
        loadDialog.show();
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                List<SparesConsume> consumes = BoxDatabase.getInstance(BoxApp.thisApp).getSparesConsumeDao().getMySparesConsume(fault.id);
                List<RepairStep> steps = BoxDatabase.getInstance(BoxApp.thisApp).getRepairStepDao().getMyRepairStep(fault.id);
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        aData.add(new AdapterData(TYPE_TITLE_1, null));
                        aData.add(new AdapterData(RepairDetailsAdapter.TYPE_SPARES_TITLE, null));
                        for (SparesConsume c : consumes) {
                            aData.add(new AdapterData(RepairDetailsAdapter.TYPE_SPARES, c));
                        }
                        aData.add(new AdapterData(0, null));
                        aData.add(new AdapterData(RepairDetailsAdapter.TYPE_TITLE_2, null));
                        for (RepairStep s : steps) {
                            aData.add(new AdapterData(RepairDetailsAdapter.TYPE_STEP, s));
                        }
                        adapter.notifyDataSetChanged();
                        loadDialog.dismiss();
                    }
                });
            }
        });
    }
    @Override
    protected void reload() {
    }
    private void addConsume(SparesConsume consume) {
        loadDialog.show();
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                BoxDatabase.getInstance(BoxApp.thisApp).getSparesConsumeDao().insertSparesConsume(consume);
                SparesConsume c = BoxDatabase.getInstance(BoxApp.thisApp).getSparesConsumeDao().getLastConsume(fault.id);
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        final int s = aData.size();
                        int i = 0;
                        for (; i < s; i++) {
                            if (aData.get(i).type == 0) {
                                aData.add(i, new AdapterData(RepairDetailsAdapter.TYPE_SPARES, c));
                                break;
                            }
                        }
                        loadDialog.dismiss();
                        adapter.notifyItemInserted(i);
                    }
                });
            }
        });
    }

    private void addStep(String content, String imgPath) {
        loadDialog.show();
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                RepairStep step = new RepairStep();
                step.deviceId = fault.id;
                step.content = content;
                step.imgPath = imgPath;
                BoxDatabase.getInstance(BoxApp.thisApp).getRepairStepDao().insertStep(step);
                RepairStep s = BoxDatabase.getInstance(BoxApp.thisApp).getRepairStepDao().getMyLastRepairStep(step.deviceId);
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        loadDialog.dismiss();
                        aData.add(new AdapterData(RepairDetailsAdapter.TYPE_STEP, s));
                        adapter.notifyItemInserted(aData.size() - 1);
                    }
                });
            }
        });
    }

    private void deleteRepair() {
        loadDialog.show();
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                fault.faultyStatus = 0;
                fault.fault = "";
                fault.repairDate = "";
                fault.finishDate = "";
                BoxDatabase.getInstance(BoxApp.thisApp).getDeviceFaultDao().deleteDeviceFault(fault);
                //删除备品消耗，为了防止全部删除，这里暂时不具备删除备品功能，修改1
                BoxDatabase.getInstance(BoxApp.thisApp).getSparesConsumeDao().deleteSparesConsume(fault.id);
                //删除维修步骤
                BoxDatabase.getInstance(BoxApp.thisApp).getRepairStepDao().deleteStep(fault.id);
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        setResult(RESULT_OK, getIntent());
                        finish();
                    }
                });
            }
        });
    }
}

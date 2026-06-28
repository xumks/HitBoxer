package com.example.hitboxer.maintain;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.EditText;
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
import com.example.hitboxer.model.DeviceFault;
import com.example.hitboxer.model.DeviceInfo;
import com.example.hitboxer.model.db.BoxDatabase;
import com.example.hitboxer.spares.DeviceNoAdapter;
import com.example.hitboxer.util.DateUtil;
import com.example.hitboxer.view.LoadDialog;
import com.example.hitboxer.view.OnItemClickListener;

import java.util.ArrayList;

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
public class RepairReportFragment extends BoxFragment {
    private LoadDialog loadDialog;
    private TextView no;
    private EditText  name, brand, model, factory_no;
    private ArrayList<DeviceInfo> infos = new ArrayList<>();
    private DeviceInfo device;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View layout = inflater.inflate(R.layout.fragment_repair_report, container, false);
        loadDialog = new LoadDialog(getContext());
        no = layout.findViewById(R.id.tv_no);
        name = layout.findViewById(R.id.et_name);
        brand = layout.findViewById(R.id.et_brand);
        model = layout.findViewById(R.id.et_model);
        factory_no = layout.findViewById(R.id.et_factory_no);
        EditText fault = layout.findViewById(R.id.et_fault);
        no.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getDevices();
            }
        });

        layout.findViewById(R.id.tv_ok).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (device == null) {
                    Toast.makeText(BoxApp.thisApp, "请选择设备", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (fault.getText().toString().trim().isEmpty()) {
                    Toast.makeText(BoxApp.thisApp, "请填写故障", Toast.LENGTH_SHORT).show();
                    return;
                }
                loadDialog.show();
                DeviceFault dFault = new DeviceFault();
                dFault.deviceId1 = device.id;
               // Toast.makeText(getContext(),"这台设备的ID？"+device.id, Toast.LENGTH_SHORT).show();
                dFault.number = device.number;
                dFault.name = device.name;
                dFault.brand = device.brand;
                dFault.model = device.model;
                dFault.fault = fault.getText().toString().trim();
                dFault.repairDate = DateUtil.getDateLine(System.currentTimeMillis());
                dFault.faultyStatus = 1;
                AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
                    @Override
                    public void run() {
                        //故障报修01
                        BoxDatabase.getInstance(BoxApp.thisApp).getDeviceFaultDao().insertDeviceFault(dFault);
                        new Handler(Looper.getMainLooper()).post(new Runnable() {
                            @Override
                            public void run() {
                                loadDialog.dismiss();
                                device = null;
                                no.setText("");
                                name.setText("");
                                brand.setText("");
                                model.setText("");
                                factory_no.setText("");
                                fault.setText("");
                                Toast.makeText(BoxApp.thisApp, "报修成功", Toast.LENGTH_SHORT).show();
                            }
                        });
                    }

                });
            }
        });
        return layout;
    }

    @Override
    protected void reload() {

    }

    @SuppressLint("WrongConstant")
    public static PopupWindow createWindow(Context context, ArrayList<DeviceInfo> infos, int width, int height, OnItemClickListener l) {
        RecyclerView rl = new RecyclerView(context);
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.MATCH_PARENT);

        rl.setLayoutParams(lp);

        rl.setLayoutManager(new LinearLayoutManager(context));
        DeviceNoAdapter adapter = new DeviceNoAdapter(infos);
        rl.setAdapter(adapter);
        rl.setMinimumWidth(100);
        PopupWindow window = new PopupWindow(rl, width, height);
        window.setBackgroundDrawable(context.getResources().getDrawable(R.drawable.rec_corner_3_fff,null));
        window.setElevation(10);
        window.setOutsideTouchable(true);
        adapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                l.onItemClick(adapter, v, position);
            }
        });

        return window;
    }

    private void getDevices() {
        loadDialog.show();
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                infos.clear();
                infos.addAll(BoxDatabase.getInstance(BoxApp.thisApp).getDeviceInfoDao().getDeviceInfos());
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        if (!loadDialog.isShowing()) return;
                        loadDialog.dismiss();
                        PopupWindow[] window = {null};
                        OnItemClickListener l = new OnItemClickListener() {
                            @Override
                            public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                                window[0].dismiss();
                                device = infos.get(position);
                                no.setText(device.number);
                                name.setText(device.name);
                                brand.setText(device.brand);
                                model.setText(device.model);
                                factory_no.setText(device.factoryNo);
                            }
                        };
                        window[0] = RepairReportFragment.createWindow(getContext(), infos, no.getWidth(), 900, l);
                        window[0].showAsDropDown(no, 0, 20);
                    }
                });
            }
        });
    }
}

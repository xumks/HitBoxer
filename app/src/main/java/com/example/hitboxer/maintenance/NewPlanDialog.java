package com.example.hitboxer.maintenance;

import android.app.Dialog;
import android.content.Context;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hitboxer.BoxApp;
import com.example.hitboxer.R;
import com.example.hitboxer.model.DeviceInfo;
import com.example.hitboxer.spares.DeviceNoAdapter;
import com.example.hitboxer.util.ViewUtil;
import com.example.hitboxer.view.OnItemClickListener;

import java.util.ArrayList;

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
public class NewPlanDialog extends Dialog {
    private DeviceInfo device;
    private OnOkListener l;

    public NewPlanDialog(@NonNull Context context) {
        this(context, R.style.bottom_dialog_no_frame);
    }

    public NewPlanDialog(@NonNull Context context, int themeResId) {
        super(context, themeResId);
        View layout = LayoutInflater.from(context).inflate(R.layout.dialog_new_plan, null);
        setContentView(layout);
        TextView no = layout.findViewById(R.id.tv_no);
        no.setOnClickListener(new View.OnClickListener() {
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
                        no.setText(device.number);
                    }
                };
                window[0] = MaintenanceItemsFragment.createWindow(getContext(), new DeviceNoAdapter(infos), infos, no.getWidth(), 600, l);
                window[0].showAsDropDown(no, 0, 20);
            }
        });
        layout.findViewById(R.id.tv_ok).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (ViewUtil.isFastDoubleClick()) return;
                if (device == null) {
                    Toast.makeText(BoxApp.thisApp, "请选择设备编号", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (l == null) return;
                l.onOk(device);
            }
        });
        getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        getWindow().setGravity(Gravity.BOTTOM);
    }

    public void setOnOkListener(OnOkListener l) {
        this.l = l;
    }

    interface OnOkListener {
        void onOk(DeviceInfo device);
    }
}

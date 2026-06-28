package com.example.hitboxer.maintenance;

import android.app.Dialog;
import android.content.Context;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hitboxer.BoxApp;
import com.example.hitboxer.R;
import com.example.hitboxer.info.BaseInfoAdapter;
import com.example.hitboxer.view.OnItemClickListener;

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
public class NewMaintenanceItemDialog extends Dialog {

    private OnOkListener l;

    public NewMaintenanceItemDialog(@NonNull Context context) {
        this(context, R.style.bottom_dialog_no_frame);
    }

    public NewMaintenanceItemDialog(@NonNull Context context, int themeResId) {
        super(context, themeResId);
        View layout = LayoutInflater.from(context).inflate(R.layout.dialog_new_maintenance_item, null);
        setContentView(layout);
        final int[] t = {1};
        EditText content = layout.findViewById(R.id.et_item);
        TextView type = layout.findViewById(R.id.tv_item_type);
        type.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                PopupWindow[] window = {null};
                View.OnClickListener l = new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        window[0].dismiss();
                        type.setText(((TextView) view).getText());
                        if (view.getId() == R.id.tv_month) {
                            t[0] = 1;
                        } else if (view.getId() == R.id.tv_quarter) {
                            t[0] = 2;
                        } else if (view.getId() == R.id.tv_half) {
                            t[0] = 3;
                        } else if (view.getId() == R.id.tv_year) {
                            t[0] = 4;
                        }

                    }
                };
                window[0] = createWindow(view.getContext(), type.getWidth(), l);
                window[0].showAsDropDown(type, 0, 20);
            }
        });
        findViewById(R.id.tv_ok).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (content.getText().toString().trim().isEmpty()) {
                    Toast.makeText(BoxApp.thisApp, "请填写项目", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (l == null) return;
                l.onOk(t[0], content.getText().toString().trim());
            }
        });
        getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        getWindow().setGravity(Gravity.BOTTOM);
    }

    public PopupWindow createWindow(Context context, int width, View.OnClickListener l) {
        View layout = LayoutInflater.from(context).inflate(R.layout.layout_item_type, null);
        layout.findViewById(R.id.tv_month).setOnClickListener(l);
        layout.findViewById(R.id.tv_quarter).setOnClickListener(l);
        layout.findViewById(R.id.tv_half).setOnClickListener(l);
        layout.findViewById(R.id.tv_year).setOnClickListener(l);
        PopupWindow window = new PopupWindow(layout, width, WindowManager.LayoutParams.WRAP_CONTENT);
        window.setBackgroundDrawable(context.getResources().getDrawable(R.drawable.rec_corner_3_fff, null));
        window.setElevation(10);
        window.setOutsideTouchable(true);

        return window;
    }

    public void setOnOkListener(OnOkListener l) {
        this.l = l;
    }

    interface OnOkListener {
        void onOk(int type, String content);
    }
}

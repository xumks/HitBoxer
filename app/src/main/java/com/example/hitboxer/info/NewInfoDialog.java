package com.example.hitboxer.info;

import android.app.Dialog;
import android.content.Context;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.example.hitboxer.R;

/**
 * @Package: com.example.hitboxer.info
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/6
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/6
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public class NewInfoDialog extends Dialog {

    private TextView maintenance, vImport;
    public NewInfoDialog(@NonNull Context context) {
        this(context, R.style.bottom_dialog_no_frame);
    }

    public NewInfoDialog(@NonNull Context context, int themeResId) {
        super(context, themeResId);
        View layout = LayoutInflater.from(context).inflate(R.layout.dialog_new_device_info, null);
        setContentView(layout);
        maintenance = layout.findViewById(R.id.tv_maintenance);
        vImport = layout.findViewById(R.id.tv_import);
        getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        getWindow().setGravity(Gravity.BOTTOM);
    }

    public void setMaintenance (View.OnClickListener l) {
        maintenance.setOnClickListener(l);
    }

    public void setImport(View.OnClickListener l) {
        vImport.setOnClickListener(l);
    }
}

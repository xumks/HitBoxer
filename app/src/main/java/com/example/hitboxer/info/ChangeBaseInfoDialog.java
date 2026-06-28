package com.example.hitboxer.info;

import android.app.Dialog;
import android.content.Context;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.example.hitboxer.R;

/**
 * @Package: com.example.hitboxer.info
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/7
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/7
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public class ChangeBaseInfoDialog extends Dialog {
    private TextView vTitle, vOk;
    private EditText vPosition, vDate, vStatus;

    public ChangeBaseInfoDialog(@NonNull Context context) {
        this(context, R.style.bottom_dialog_no_frame);
    }

    public ChangeBaseInfoDialog(@NonNull Context context, int themeResId) {
        super(context, themeResId);
        View layout = LayoutInflater.from(context).inflate(R.layout.dialog_change_base_info, null);
        setContentView(layout);
        vTitle = layout.findViewById(R.id.tv_title);
        vPosition = layout.findViewById(R.id.et_position);
        vDate = layout.findViewById(R.id.et_date);
        vStatus = layout.findViewById(R.id.et_status);
        vOk = layout.findViewById(R.id.tv_ok);
        getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        getWindow().setGravity(Gravity.BOTTOM);
    }

    public ChangeBaseInfoDialog setMyTitle (String title) {
        vTitle.setText(title);
        return this;
    }
    public ChangeBaseInfoDialog setPosition (String p) {
        vPosition.setText(p);
        return this;
    }
    public ChangeBaseInfoDialog setDate (String d) {
        vDate.setText(d);
        return this;
    }
    public ChangeBaseInfoDialog setStatus (String s) {
        vStatus.setText(s);
        return this;
    }
    public void setOkListener (OnOkListener l) {
        vOk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (l == null) return;
                l.onOk(vPosition.getText().toString().trim(), vDate.getText().toString().trim(), vStatus.getText().toString().trim());
            }
        });
    }

    interface OnOkListener {
        void onOk (String p, String d, String s);
    }
}

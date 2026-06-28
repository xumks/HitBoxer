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
 * @CreateDate: 2023/7/6
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/6
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public class NewBaseInfoDialog extends Dialog {
    private TextView vTitle, vOk;
    private EditText name;

    public NewBaseInfoDialog(@NonNull Context context) {
        this(context, R.style.bottom_dialog_no_frame);
    }

    public NewBaseInfoDialog(@NonNull Context context, int themeResId) {
        super(context, themeResId);
        View layout = LayoutInflater.from(context).inflate(R.layout.dialog_new_base_info, null);
        setContentView(layout);
        vTitle = layout.findViewById(R.id.tv_title);
        name = layout.findViewById(R.id.et_name);
        vOk = layout.findViewById(R.id.tv_ok);
        getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        getWindow().setGravity(Gravity.BOTTOM);
    }

    public NewBaseInfoDialog setMyTitle (String title) {
        vTitle.setText(title);
        return this;
    }
    public void setOkListener (OnOkListener l) {
        vOk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (l == null) return;
                l.onOk(name.getText().toString().trim());
            }
        });
    }

    interface OnOkListener {
        void onOk (String name);
    }
}

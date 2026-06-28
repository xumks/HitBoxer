package com.example.hitboxer.view;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.example.hitboxer.R;

/**
 * @Package: com.example.hitboxer.view
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/6
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/6
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public class TipDialog extends Dialog {
    private TextView vContent, vOk;

    public TipDialog(@NonNull Context context) {
        this(context, R.style.dialog_no_frame);
    }

    public TipDialog(@NonNull Context context, int themeResId) {
        super(context, themeResId);
        View layout = LayoutInflater.from(context).inflate(R.layout.dialog_tip, null);
        setContentView(layout);
        vContent = layout.findViewById(R.id.tv_content);
        vOk = layout.findViewById(R.id.tv_ok);
        layout.findViewById(R.id.tv_cancel).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cancel();
            }
        });
        getWindow().setLayout(WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT);
    }

    public TipDialog setContent (String content) {
        vContent.setText(content);
        return this;
    }

    public void setOkListener (View.OnClickListener l) {
        vOk.setOnClickListener(l);
    }
}

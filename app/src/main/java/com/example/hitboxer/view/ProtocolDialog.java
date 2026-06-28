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
 * @CreateDate: 2023/7/14
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/14
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public class ProtocolDialog extends Dialog {
    private TextView vContent, ok, cancel;
    public ProtocolDialog(@NonNull Context context) {
        this(context, R.style.dialog_no_frame);
    }

    public ProtocolDialog(@NonNull Context context, int themeResId) {
        super(context, themeResId);
        View layout = LayoutInflater.from(context).inflate(R.layout.dialog_protocol, null);
        setContentView(layout);
        vContent = layout.findViewById(R.id.tv_content);
        ok = layout.findViewById(R.id.tv_agree);
        cancel = layout.findViewById(R.id.tv_unagree);
        setCanceledOnTouchOutside(false);
        getWindow().setLayout(WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT);
    }

    public ProtocolDialog setContent (CharSequence content) {
        vContent.setText(content);
        return this;
    }

    public void setAgreeListener (View.OnClickListener l) {
        ok.setOnClickListener(l);
    }

    public void setRefuseListener (View.OnClickListener l) {
        cancel.setOnClickListener(l);
    }
}

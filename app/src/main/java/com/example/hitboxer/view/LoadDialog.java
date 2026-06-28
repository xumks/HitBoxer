package com.example.hitboxer.view;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.ProgressBar;

import androidx.annotation.NonNull;

import com.example.hitboxer.R;

/**
 * @Title:
 * @Package: com.ldartj.inspection.common.view
 * @Description:
 * @author: 创客软件工作室
 * @date: 2022/1/17 19:53
 * @version: V1.0
 */
public class LoadDialog extends Dialog {
    private ProgressBar bar;
    public LoadDialog(@NonNull Context context) {
        this(context, R.style.dialog_transparent_background);
    }

    public LoadDialog(@NonNull Context context, int themeResId) {
        super(context, themeResId);
        View layout = LayoutInflater.from(context).inflate( R.layout.dialog_load, null);
        bar = layout.findViewById(R.id.loading_progress);
        setContentView(layout);

        getWindow().setLayout(WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT);
        setCanceledOnTouchOutside(false);
    }

    @Override
    public void show() {
        bar.setVisibility(View.VISIBLE);
        super.show();
    }

    @Override
    public void dismiss() {
        super.dismiss();
        bar.setVisibility(View.INVISIBLE);
    }

    @Override
    public void cancel() {
        super.cancel();
        bar.setVisibility(View.INVISIBLE);
    }
}

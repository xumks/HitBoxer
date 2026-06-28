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
public class YinsixieyiDialog extends Dialog {

    private TextView yinsixieyi, fuwuxieyi,shiyongfangfa,banben,women;
    public YinsixieyiDialog(@NonNull Context context) {
        this(context, R.style.bottom_dialog_no_frame);
    }

    public YinsixieyiDialog(@NonNull Context context, int themeResId) {
        super(context, themeResId);
        View layout = LayoutInflater.from(context).inflate(R.layout.dialog_yinsixieyi_info, null);
        setContentView(layout);
        yinsixieyi = layout.findViewById(R.id.tv_yinsixieyi);
       // fuwuxieyi = layout.findViewById(R.id.tv_fuwuxieyi);
        shiyongfangfa = layout.findViewById(R.id.tv_shiyongfangfa);
        banben = layout.findViewById(R.id.tv_banben);
        women = layout.findViewById(R.id.tv_women);
        getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        getWindow().setGravity(Gravity.BOTTOM);
    }

    public void setYinsixieyi (View.OnClickListener l) {
        yinsixieyi.setOnClickListener(l);
    }

    public void setFuwuxieyi(View.OnClickListener l) {
       // fuwuxieyi.setOnClickListener(l);
    }
    public void setShiyongfangfa (View.OnClickListener l) {
        shiyongfangfa.setOnClickListener(l);
    }

    public void setBanben(View.OnClickListener l) {
        banben.setOnClickListener(l);
    }
    public void setWomen (View.OnClickListener l) {
        women.setOnClickListener(l);
    }
}

package com.example.hitboxer;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.hitboxer.util.PreferenceUtil;
import com.example.hitboxer.view.ProtocolDialog;

/**
 * @Package: com.example.hitboxer
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/14
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/14
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public class GuideActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_guide);

        if (!PreferenceUtil.getBoolean("agree")) {
            ProtocolDialog dialog = new ProtocolDialog(this);
            dialog.setAgreeListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialog.dismiss();
                    PreferenceUtil.saveBoolean("agree", true);
                    startActivity(new Intent(GuideActivity.this, MainActivity.class));
                    finish();
                }
            });
            dialog.setRefuseListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialog.dismiss();
                    startActivity(new Intent(GuideActivity.this, MainActivity.class));
                    finish();
                }
            });
            dialog.show();
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
               // PreferenceUtil.saveBoolean("agree", false);
                startActivity(new Intent(GuideActivity.this, MainActivity.class));
                finish();
            }
        }, 1500);
    }
}

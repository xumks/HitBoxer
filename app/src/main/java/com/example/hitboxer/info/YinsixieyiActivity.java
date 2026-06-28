package com.example.hitboxer.info;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hitboxer.AsyncTask;
import com.example.hitboxer.BoxActivity;
import com.example.hitboxer.BoxApp;
import com.example.hitboxer.R;
import com.example.hitboxer.model.Brand;
import com.example.hitboxer.model.DeviceInfo;
import com.example.hitboxer.model.Model;
import com.example.hitboxer.model.Name;
import com.example.hitboxer.model.Producer;
import com.example.hitboxer.model.Type;
import com.example.hitboxer.model.Voltage;
import com.example.hitboxer.model.db.BoxDatabase;
import com.example.hitboxer.view.LoadDialog;
import com.example.hitboxer.view.OnItemClickListener;

import java.util.ArrayList;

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
public class YinsixieyiActivity extends BoxActivity {
    private LoadDialog loadDialog;

    @Override
    protected int getLayoutId() {
        return R.layout.activity_yinsixieyi;
    }

    @Override
    protected void initView() {
        ((TextView) findViewById(R.id.tv_title)).setText("隐私协议");
        findViewById(R.id.iv_back).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
        loadDialog = new LoadDialog(this);
    }

    @Override
    protected void initData() {

    }

    @Override
    protected void reload() {

    }



}

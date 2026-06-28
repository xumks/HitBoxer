package com.example.hitboxer.info;

import android.view.View;
import android.widget.TextView;

import com.example.hitboxer.BoxActivity;
import com.example.hitboxer.R;
import com.example.hitboxer.view.LoadDialog;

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
public class ShiyongfangfaActivity extends BoxActivity {
    private LoadDialog loadDialog;

    @Override
    protected int getLayoutId() {
        return R.layout.activity_shiyongfangfa;
    }

    @Override
    protected void initView() {
        ((TextView) findViewById(R.id.tv_title)).setText("软件使用方法");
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

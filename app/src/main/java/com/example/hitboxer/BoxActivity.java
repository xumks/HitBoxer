package com.example.hitboxer;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

/**
 * @Package: com.example.hitboxer
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/5
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/5
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public abstract class BoxActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(getLayoutId());
        initView();
        initData();


    }

    protected abstract int getLayoutId();

    protected abstract void initView();

    protected abstract void initData();

    protected abstract void reload();
}

package com.example.hitboxer;

import android.app.Application;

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
public class BoxApp extends Application {
    public static BoxApp thisApp;

    @Override
    public void onCreate() {
        super.onCreate();
        thisApp = this;
    }
}

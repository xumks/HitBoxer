package com.example.hitboxer;

import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.example.hitboxer.info.InfoFragment;
import com.example.hitboxer.maintain.MaintainFragment;
import com.example.hitboxer.maintenance.MaintenanceFragment;
import com.example.hitboxer.model.db.BoxDatabase;
import com.example.hitboxer.overview.OverviewFragment;
import com.example.hitboxer.spares.SparesFragment;
import com.umeng.commonsdk.UMConfigure;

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
public class MainActivity extends BoxActivity{

    private Fragment overviewFragment, infoFragment, maintenanceFragment, maintainFragment, sparesFragment;


    @Override
    protected int getLayoutId() {
        return R.layout.activity_main;
    }

    @Override
    protected void initView() {

        ViewPager2 pager2 = findViewById(R.id.vp);
        pager2.setUserInputEnabled(false);
        pager2.setAdapter(new FragmentStateAdapter(this) {
            @NonNull
            @Override
            public Fragment createFragment(int position) {
                if (position == 0) {
                    overviewFragment = new OverviewFragment();
                    return overviewFragment;
                } else if (position == 1) {
                    infoFragment = new InfoFragment();
                    return infoFragment;
                } else if (position == 2) {
                    maintenanceFragment = new MaintenanceFragment();
                    return maintenanceFragment;
                } else if (position == 3) {
                    maintainFragment = new MaintainFragment();
                    return maintainFragment;
                } else if (position == 4) {
                    sparesFragment = new SparesFragment();
                    return sparesFragment;
                }
                return null;
            }

            @Override
            public int getItemCount() {
                return 5;
            }
        });
        CheckBox cOverview = findViewById(R.id.cb_overview);
        CheckBox cInfo = findViewById(R.id.cb_info);
        CheckBox cMaintenance = findViewById(R.id.cb_maintenance);
        CheckBox cMaintain = findViewById(R.id.cb_maintain);
        CheckBox cSpares = findViewById(R.id.cb_spares);
        CompoundButton.OnCheckedChangeListener l = new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton btn, boolean b) {
                if (!b) return;
                if (btn.getId() == R.id.cb_overview) {
                    cOverview.setEnabled(false);
                    cInfo.setEnabled(true);
                    cMaintenance.setEnabled(true);
                    cMaintain.setEnabled(true);
                    cSpares.setEnabled(true);
                    cInfo.setChecked(false);
                    cMaintenance.setChecked(false);
                    cMaintain.setChecked(false);
                    cSpares.setChecked(false);
                    pager2.setCurrentItem(0, false);
                } else  if (btn.getId() == R.id.cb_info) {
                    cOverview.setEnabled(true);
                    cInfo.setEnabled(false);
                    cMaintenance.setEnabled(true);
                    cMaintain.setEnabled(true);
                    cSpares.setEnabled(true);
                    cOverview.setChecked(false);
                    cMaintenance.setChecked(false);
                    cMaintain.setChecked(false);
                    cSpares.setChecked(false);
                    pager2.setCurrentItem(1, false);
                } else if (btn.getId() == R.id.cb_maintenance) {
                    cOverview.setEnabled(true);
                    cInfo.setEnabled(true);
                    cMaintenance.setEnabled(false);
                    cMaintain.setEnabled(true);
                    cSpares.setEnabled(true);
                    cOverview.setChecked(false);
                    cInfo.setChecked(false);
                    cMaintain.setChecked(false);
                    cSpares.setChecked(false);
                    pager2.setCurrentItem(2, false);
                } else if (btn.getId() == R.id.cb_maintain) {
                    cOverview.setEnabled(true);
                    cInfo.setEnabled(true);
                    cMaintenance.setEnabled(true);
                    cMaintain.setEnabled(false);
                    cSpares.setEnabled(true);
                    cOverview.setChecked(false);
                    cInfo.setChecked(false);
                    cMaintenance.setChecked(false);
                    cSpares.setChecked(false);
                    pager2.setCurrentItem(3, false);
                } else if (btn.getId() == R.id.cb_spares) {
                    cOverview.setEnabled(true);
                    cInfo.setEnabled(true);
                    cMaintenance.setEnabled(true);
                    cMaintain.setEnabled(true);
                    cSpares.setEnabled(false);
                    cOverview.setChecked(false);
                    cInfo.setChecked(false);
                    cMaintenance.setChecked(false);
                    cMaintain.setChecked(false);
                    pager2.setCurrentItem(4, false);
                }
            }
        };
        cOverview.setOnCheckedChangeListener(l);
        cInfo.setOnCheckedChangeListener(l);
        cMaintenance.setOnCheckedChangeListener(l);
        cMaintain.setOnCheckedChangeListener(l);
        cSpares.setOnCheckedChangeListener(l);
        /**
         * 注意: 即使您已经在AndroidManifest.xml中配置过appkey和channel值，也需要在App代码中调
         * 用初始化接口（如需要使用AndroidManifest.xml中配置好的appkey和channel值，
         * UMConfigure.init调用中appkey和channel参数请置为null）。
         */
        UMConfigure.init(this, "6499676287568a379b5fb4bb", "Umeng", UMConfigure.DEVICE_TYPE_PHONE, "");
    }

    @Override
    protected void initData() {

    }

    @Override
    protected void reload() {

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        BoxDatabase.closeDatabase();
    }
    //初始化组件化基础库, 所有友盟业务SDK都必须调用此初始化接口。
//Toast.makeText(BoxApp.thisApp, "请填写填写正确的数量", Toast.LENGTH_SHORT).show();

}

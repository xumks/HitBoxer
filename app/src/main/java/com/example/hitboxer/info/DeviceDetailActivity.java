package com.example.hitboxer.info;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.example.hitboxer.AsyncTask;
import com.example.hitboxer.BoxActivity;
import com.example.hitboxer.BoxApp;
import com.example.hitboxer.R;
import com.example.hitboxer.maintain.FaultHandlingFragment;
import com.example.hitboxer.maintenance.MaintenanceRecordFragment;
import com.example.hitboxer.model.DeviceInfo;
import com.example.hitboxer.model.db.BoxDatabase;
import com.example.hitboxer.spares.SparesConsumeFragment;
import com.example.hitboxer.spares.SparesMaterialFragment;
import com.example.hitboxer.spares.SparesQueryFragment;
import com.example.hitboxer.util.ViewUtil;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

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
public class DeviceDetailActivity extends BoxActivity {
    private TabLayoutMediator mediator;

    @Override
    protected int getLayoutId() {
        return R.layout.activity_device_detail;
    }

    @Override
    protected void initView() {
        ((TextView)findViewById(R.id.tv_title)).setText("设备详情");
        findViewById(R.id.iv_back).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
        DeviceInfo info = getIntent().getParcelableExtra("device");
        ((TextView)findViewById(R.id.xuhao_id)).setText(info.id + "");
        ((TextView)findViewById(R.id.shebeibianhao)).setText(info.number);
        ((TextView)findViewById(R.id.shebeimingcheng)).setText(info.name);
        ((TextView)findViewById(R.id.shebeipinpai)).setText(info.brand);
        ((TextView)findViewById(R.id.shebeixinghao)).setText(info.model);
        ((TextView)findViewById(R.id.shebeileixing)).setText(info.type);
        ((TextView)findViewById(R.id.chuchangriqi)).setText(info.factoryDate);
        ((TextView)findViewById(R.id.chuchangbianhao)).setText(info.factoryNo);
        ((TextView)findViewById(R.id.shebeidianya)).setText(info.voltage);
        ((TextView)findViewById(R.id.shebeichandi)).setText(info.producer);
        TextView vPos = findViewById(R.id.cunfangweizhi);
        TextView vStatus = findViewById(R.id.shebeizhuangtai);
        TextView vBuyDate = findViewById(R.id.caigouriqi);
        vPos.setText(info.position);
        vStatus.setText(info.status);
        vBuyDate.setText(info.buyDate);
        findViewById(R.id.iv_menu).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (ViewUtil.isFastDoubleClick()) return;
                ChangeBaseInfoDialog dialog = new ChangeBaseInfoDialog(view.getContext())
                        .setMyTitle("设备基础信息修改").setPosition(info.position).setDate(info.buyDate).setStatus(info.status);
                dialog.setOkListener(new ChangeBaseInfoDialog.OnOkListener() {
                    @Override
                    public void onOk(String p, String d, String s) {
                        if (p.isEmpty()) {
                            Toast.makeText(BoxApp.thisApp, "请填写存放位置", Toast.LENGTH_SHORT).show();
                            return;
                        }
                        if (d.isEmpty()) {
                            Toast.makeText(BoxApp.thisApp, "请填写采购日期", Toast.LENGTH_SHORT).show();
                            return;
                        }
                        if (s.isEmpty()) {
                            Toast.makeText(BoxApp.thisApp, "请填写设备状态", Toast.LENGTH_SHORT).show();
                            return;
                        }
                        info.position = p;
                        info.buyDate = d;
                        info.status = s;
                        vPos.setText(p);
                        vStatus.setText(s);
                        vBuyDate.setText(d);
                        dialog.dismiss();
                        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
                            @Override
                            public void run() {
                                BoxDatabase.getInstance(BoxApp.thisApp).getDeviceInfoDao().insertDeviceInfos(info);
                            }
                        });
                        setResult(RESULT_OK);
                    }
                });
                dialog.show();
            }
        });
        ViewPager2 pager2 = findViewById(R.id.vp);
        pager2.setAdapter(new FragmentStateAdapter(this) {
            @NonNull
            @Override
            public Fragment createFragment(int position) {
                if (position == 0) {
                    FaultHandlingFragment fragment = new FaultHandlingFragment(3);
                    Bundle bundle = new Bundle();
                    bundle.putString("deviceNo", info.number);
                    fragment.setArguments(bundle);
                    return fragment;
                } else if (position == 1) {
                    return new MaintenanceRecordFragment(info.number);
                }else if (position == 2) {
                    return new SparesConsumeFragment(info.id);
                }else {
                    return new SparesQueryFragment(info.model);
                }
            }

            @Override
            public int getItemCount() {
                return 4;
            }
        });
        mediator = new TabLayoutMediator(findViewById(R.id.tab), pager2, new TabLayoutMediator.TabConfigurationStrategy() {
            @Override
            public void onConfigureTab(@NonNull TabLayout.Tab tab, int position) {
                if (position == 0) {
                    tab.setText("维修履历");
                } else if (position == 1) {
                    tab.setText("保养记录");
                } else if (position == 2){
                    tab.setText("备品消耗");
                }else if (position == 3){
                    tab.setText("备品清单");
                }
            }
        });
        mediator.attach();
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
        mediator.detach();
    }
}

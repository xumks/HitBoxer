package com.example.hitboxer.info;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.example.hitboxer.BoxActivity;
import com.example.hitboxer.R;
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
public class BaseInfoPreserveActivity extends BoxActivity {
    private TabLayoutMediator mediator;

    @Override
    protected int getLayoutId() {
        return R.layout.activity_base_info_preserve;
    }

    @Override
    protected void initView() {
        ((TextView)findViewById(R.id.tv_title)).setText("设备基础信息维护");
        findViewById(R.id.iv_back).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
        ViewPager2 pager2 = findViewById(R.id.vp);
        pager2.setAdapter(new FragmentStateAdapter(this) {
            @NonNull
            @Override
            public Fragment createFragment(int position) {
                return new BaseInfoFragment(position);
            }

            @Override
            public int getItemCount() {
                return 6;
            }
        });
        mediator = new TabLayoutMediator(findViewById(R.id.tab), pager2, new TabLayoutMediator.TabConfigurationStrategy() {
            @Override
            public void onConfigureTab(@NonNull TabLayout.Tab tab, int position) {
                if (position == 0) {
                    tab.setText("设备类型");
                } else if (position == 1) {
                    tab.setText("设备名称");
                } else if (position == 2){
                    tab.setText("设备品牌");
                } else if (position == 3){
                    tab.setText("设备型号");
                } else if (position == 4){
                    tab.setText("设备产地");
                } else if (position == 5){
                    tab.setText("设备电压");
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

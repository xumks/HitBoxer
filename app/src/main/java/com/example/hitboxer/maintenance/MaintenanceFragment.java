package com.example.hitboxer.maintenance;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.example.hitboxer.BoxFragment;
import com.example.hitboxer.R;
import com.example.hitboxer.spares.SparesConsumeFragment;
import com.example.hitboxer.spares.SparesMaterialFragment;
import com.example.hitboxer.spares.SparesQueryFragment;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/**
 * @Package: com.example.hitboxer.maintenance
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/5
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/5
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public class MaintenanceFragment extends BoxFragment {
    private TabLayoutMediator mediator;
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View layout = inflater.inflate(R.layout.fragment_spares, container, false);
        ((TextView)layout.findViewById(R.id.tv_title)).setText("设备保养");
        ViewPager2 pager2 = layout.findViewById(R.id.vp);
        pager2.setAdapter(new FragmentStateAdapter(getActivity()) {
            @NonNull
            @Override
            public Fragment createFragment(int position) {
                if (position == 0) {
                    return new MaintenanceItemsFragment();
                } else if (position == 1) {
                    return new MaintenancePlanFragment();
                } else {
                    return new MaintenanceRecordFragment("");
                }
            }

            @Override
            public int getItemCount() {
                return 3;
            }
        });
        mediator = new TabLayoutMediator(layout.findViewById(R.id.tab), pager2, new TabLayoutMediator.TabConfigurationStrategy() {
            @Override
            public void onConfigureTab(@NonNull TabLayout.Tab tab, int position) {
                if (position == 0) {
                    tab.setText("保养项目");
                } else if (position == 1) {
                    tab.setText("等待保养");
                } else if (position == 2){
                    tab.setText("保养记录");
                }
            }
        });
        mediator.attach();
        return layout;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        mediator.detach();
    }

    @Override
    protected void reload() {

    }
}

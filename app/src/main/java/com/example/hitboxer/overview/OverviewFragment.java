package com.example.hitboxer.overview;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.app.ActivityCompat;

import com.example.hitboxer.AsyncTask;
import com.example.hitboxer.BoxApp;
import com.example.hitboxer.BoxFragment;
import com.example.hitboxer.R;
import com.example.hitboxer.info.BanbenActivity;
import com.example.hitboxer.info.BaseInfoPreserveActivity;
import com.example.hitboxer.info.FuwuxieyiActivity;
import com.example.hitboxer.info.ImportNewDeviceActivity;
import com.example.hitboxer.info.NewInfoDialog;
import com.example.hitboxer.info.ShiyongfangfaActivity;
import com.example.hitboxer.info.WomenActivity;
import com.example.hitboxer.info.YinsixieyiActivity;
import com.example.hitboxer.info.YinsixieyiDialog;
import com.example.hitboxer.model.db.BoxDatabase;
import com.example.hitboxer.util.DateUtil;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import lecho.lib.hellocharts.model.Axis;
import lecho.lib.hellocharts.model.AxisValue;
import lecho.lib.hellocharts.model.Column;
import lecho.lib.hellocharts.model.ColumnChartData;
import lecho.lib.hellocharts.model.SubcolumnValue;
import lecho.lib.hellocharts.model.Viewport;
import lecho.lib.hellocharts.view.ColumnChartView;

/**
 * @Package: com.example.hitboxer.overview
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/5
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/5
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public class OverviewFragment extends BoxFragment {
    private ColumnChartView chartView;
    private TextView shebeishuliang, shebeizhonglei, beipinzhonglei, leijiweixiudan, leijibaoyang,
            leijibeipin, daiweixiu, daibaoyang, chukushuliang;
    private int blue = Color.parseColor("#4472c4");
    private int yellow = Color.parseColor("#ED7D31");
    private ImageView caidan;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View layout = inflater.inflate(R.layout.fragment_overview, container, false);
        initView(layout);
        initData();
        getDailyStatistics();
        return layout;
    }

    private void initView(View layout) {
        ((TextView) layout.findViewById(R.id.tv_title)).setText(R.string.device_overview);
        caidan = layout.findViewById(R.id.caidan);
        caidan.setVisibility(View.VISIBLE);
        shebeishuliang = layout.findViewById(R.id.shebeishuliang);
        shebeizhonglei = layout.findViewById(R.id.shebeizhonglei);
        beipinzhonglei = layout.findViewById(R.id.beipinzhonglei);
        leijiweixiudan = layout.findViewById(R.id.leijiweixiudan);
        leijibaoyang = layout.findViewById(R.id.leijibaoyang);
        leijibeipin = layout.findViewById(R.id.leijibeipin);
        daiweixiu = layout.findViewById(R.id.daiweixiu);
        daibaoyang = layout.findViewById(R.id.daibaoyang);
        chukushuliang = layout.findViewById(R.id.chukushuliang);
        chartView = layout.findViewById(R.id.chart);
        ((RadioGroup) layout.findViewById(R.id.rg_statistics)).setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                if (i == R.id.rb_day) {
                    getDailyStatistics();
                } else if (i == R.id.rb_week) {
                    getWeekStatistics();
                } else if (i == R.id.rb_month) {
                    getMonthlyStatistics();
                } else if (i == R.id.rb_year) {
                    getYearStatistics();
                }
            }
        });
        caidan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                    YinsixieyiDialog dialog = new YinsixieyiDialog(view.getContext());
                dialog.setYinsixieyi(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                        startActivity(new Intent(getContext(), YinsixieyiActivity.class));
                    }
                });
                dialog.setFuwuxieyi(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                        startActivity(new Intent(getContext(), FuwuxieyiActivity.class));
                    }
                });
                dialog.setShiyongfangfa(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                        startActivity(new Intent(getContext(), ShiyongfangfaActivity.class));
                    }
                });
                dialog.setBanben(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                        startActivity(new Intent(getContext(), BanbenActivity.class));
                    }
                });
                dialog.setWomen(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                        startActivity(new Intent(getContext(), WomenActivity.class));
                    }
                });
                dialog.show();
            }
        });
    }

    @Override
    protected void reload() {
        initData();//我新增的
        getDailyStatistics();//我新增的
    }

    private void initData() {
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                final long deviceCount = BoxDatabase.getInstance(BoxApp.thisApp).getDeviceInfoDao().countDevice();   //设备总数
                final long typeCount = BoxDatabase.getInstance(BoxApp.thisApp).getModelDao().countType();  //设备种类
                final long sparesCount = BoxDatabase.getInstance(BoxApp.thisApp).getSparesDao().countSpares(); //备品种类
                final long repairCount = BoxDatabase.getInstance(BoxApp.thisApp).getDeviceFaultDao().countFaultyDeviceFinished(); //累计维修单
                final long MaintenanceRecordCount = BoxDatabase.getInstance(BoxApp.thisApp).getMaintenanceRecordDao().countMaintenanceRecords();
                final long ConsumeCount = BoxDatabase.getInstance(BoxApp.thisApp).getSparesConsumeDao().countConsume();   //备品出库次数
                final long faultCount = BoxDatabase.getInstance(BoxApp.thisApp).getDeviceFaultDao().countFaultyDevice();   //待维修
                final long willMaintenance = BoxDatabase.getInstance(BoxApp.thisApp).getMaintenancePlanDao().countWillMaintenance(System.currentTimeMillis());//待保养
                final long sparesConsumeCount = BoxDatabase.getInstance(BoxApp.thisApp).getSparesConsumeDao().sumSpares();  //备品出库数量

                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        shebeishuliang.setText(deviceCount + "");
                        shebeizhonglei.setText(typeCount + "");
                        beipinzhonglei.setText(sparesCount + "");
                        leijiweixiudan.setText(repairCount + "");
                        daiweixiu.setText(faultCount + "");
                        leijibaoyang.setText(MaintenanceRecordCount + "");
                        leijibeipin.setText(ConsumeCount + "");
                        daibaoyang.setText(willMaintenance + "");
                        chukushuliang.setText(sparesConsumeCount + "");
                    }
                });
            }
        });
    }

    private void getDailyStatistics() {
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                final long curTime = System.currentTimeMillis();
                long preTime;
                ArrayList<Column> columns = new ArrayList<>(7);
                ArrayList<SubcolumnValue> cValues;
                ArrayList<AxisValue> values = new ArrayList<>(7);
                long[] max = {0};
                long cur1;
                long cur2;
                for (int j = 0, x = 7 - 1; j < 7; j++, x--) {
                    preTime = curTime - (1000 * 60 * 60 * 24 * x);
                    cValues = new ArrayList<>(7 * 2);//每个子柱的集合
                    cur1 = BoxDatabase.getInstance(BoxApp.thisApp).getDeviceFaultDao()
                            .countFinishedRange(DateUtil.getDateLine(preTime), DateUtil.getDateLine(preTime));
                    cur2 = BoxDatabase.getInstance(BoxApp.thisApp).getMaintenanceRecordDao()
                            .countMaintenanceRecordsRange(DateUtil.getDateLine(preTime), DateUtil.getDateLine(preTime));
                    max[0] = max[0] > cur1 ? max[0] : cur1;
                    max[0] = max[0] > cur2 ? max[0] : cur2;
                    cValues.add(new SubcolumnValue(cur1, blue));
                    cValues.add(new SubcolumnValue(cur2, yellow));
                    values.add(new AxisValue(j).setLabel(DateUtil.getMonthDay(preTime)));

                    columns.add(new Column(cValues).setHasLabelsOnlyForSelected(true));
                }
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        Axis axisX = new Axis().setValues(values).setName("");
                        Axis axisY = new Axis().setHasLines(true).setHasSeparationLine(true).setName("");
                        ColumnChartData chartData = new ColumnChartData(columns);
                        chartData.setAxisXBottom(axisX);
                        chartData.setAxisYLeft(axisY);
                        chartView.setColumnChartData(chartData);
                        Viewport v = chartView.getMaximumViewport();//设置ｙ轴的长度
                        v.top = max[0] + 3;
                        chartView.setCurrentViewport(v);
                    }
                });
            }
        });
    }

    private void getWeekStatistics() {
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                final int cycle = 4;
                long startTime, endTime;
                Calendar cS = Calendar.getInstance();
                cS.setTime(new Date());
                Calendar cE = Calendar.getInstance();
                cE.setTime(new Date());
                cS.setFirstDayOfWeek(Calendar.MONDAY);
                cE.setFirstDayOfWeek(Calendar.MONDAY);
                ArrayList<Column> columns = new ArrayList<>(cycle);
                ArrayList<SubcolumnValue> cValues;
                ArrayList<AxisValue> values = new ArrayList<>(cycle);
                long[] max = {0};

                long cur1;
                long cur2;
                cS.add(Calendar.WEEK_OF_YEAR, -cycle);
                cE.add(Calendar.WEEK_OF_YEAR, -cycle);
                for (int j = 0; j < cycle; j++) {
                    cS.add(Calendar.WEEK_OF_YEAR, 1);
                    cS.set(Calendar.DAY_OF_WEEK, 2);
                    cS.set(Calendar.HOUR_OF_DAY, 0);
                    cS.set(Calendar.MINUTE, 0);
                    cS.set(Calendar.SECOND, 0);
                    cE.add(Calendar.WEEK_OF_YEAR, 1);
                    cE.set(Calendar.DAY_OF_WEEK, 1);
                    cE.set(Calendar.HOUR_OF_DAY, 23);
                    cE.set(Calendar.MINUTE, 59);
                    cE.set(Calendar.SECOND, 59);
                    startTime = cS.getTime().getTime();
                    endTime = cE.getTime().getTime();
                    cValues = new ArrayList<>(2);//每个子柱的集合
                    cur1 = BoxDatabase.getInstance(BoxApp.thisApp).getDeviceFaultDao()
                            .countFinishedRange(DateUtil.getDateLine(startTime), DateUtil.getDateLine(endTime));
                    cur2 = BoxDatabase.getInstance(BoxApp.thisApp).getMaintenanceRecordDao()
                            .countMaintenanceRecordsRange(DateUtil.getDateLine(startTime), DateUtil.getDateLine(endTime));
                    max[0] = max[0] > cur1 ? max[0] : cur1;
                    max[0] = max[0] > cur2 ? max[0] : cur2;
                    cValues.add(new SubcolumnValue(cur1, blue));
                    cValues.add(new SubcolumnValue(cur2, yellow));
                    values.add(new AxisValue(j).setLabel("WK" + cS.get(Calendar.WEEK_OF_YEAR)));

                    columns.add(new Column(cValues).setHasLabelsOnlyForSelected(true));

                }
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        Axis axisX = new Axis().setValues(values).setName("");
                        Axis axisY = new Axis().setHasLines(true).setHasSeparationLine(true).setName("");
                        ColumnChartData chartData = new ColumnChartData(columns);
                        chartData.setAxisXBottom(axisX);
                        chartData.setAxisYLeft(axisY);
                        chartView.setColumnChartData(chartData);
                        Viewport v = chartView.getMaximumViewport();//设置ｙ轴的长度
                        v.top = max[0] + 3;
                        chartView.setCurrentViewport(v);
                    }
                });
            }
        });
    }

    private void getMonthlyStatistics() {
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                final int cycle = 6;
                long startTime, endTime;
                Calendar cS = Calendar.getInstance();
                cS.setTime(new Date());
                Calendar cE = Calendar.getInstance();
                cE.setTime(new Date());
                ArrayList<Column> columns = new ArrayList<>(cycle);
                ArrayList<SubcolumnValue> cValues;
                ArrayList<AxisValue> values = new ArrayList<>(cycle);
                long[] max = {0};

                long cur1;
                long cur2;
                cS.add(Calendar.MONTH, -cycle);
                cE.add(Calendar.MONTH, -cycle);
                for (int j = 0; j < cycle; j++) {
                    cS.add(Calendar.MONTH, 1);
                    cS.set(Calendar.DATE, 1);
                    cS.set(Calendar.HOUR_OF_DAY, 0);
                    cS.set(Calendar.MINUTE, 0);
                    cS.set(Calendar.SECOND, 0);
                    cE.add(Calendar.MONTH, 1);
                    cE.set(Calendar.DATE, cE.getActualMaximum(Calendar.DATE));
                    cE.set(Calendar.HOUR_OF_DAY, 23);
                    cE.set(Calendar.MINUTE, 59);
                    cE.set(Calendar.SECOND, 59);
                    startTime = cS.getTime().getTime();
                    endTime = cE.getTime().getTime();
                    cValues = new ArrayList<>(2);//每个子柱的集合
                    cur1 = BoxDatabase.getInstance(BoxApp.thisApp).getDeviceFaultDao()
                            .countFinishedRange(DateUtil.getDateLine(startTime), DateUtil.getDateLine(endTime));
                    cur2 = BoxDatabase.getInstance(BoxApp.thisApp).getMaintenanceRecordDao()
                            .countMaintenanceRecordsRange(DateUtil.getDateLine(startTime), DateUtil.getDateLine(endTime));
                    max[0] = max[0] > cur1 ? max[0] : cur1;
                    max[0] = max[0] > cur2 ? max[0] : cur2;
                    cValues.add(new SubcolumnValue(cur1, blue));
                    cValues.add(new SubcolumnValue(cur2, yellow));
                    values.add(new AxisValue(j).setLabel(DateUtil.getMonth(endTime)));

                    columns.add(new Column(cValues).setHasLabelsOnlyForSelected(true));
                }
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        Axis axisX = new Axis().setValues(values).setName("");
                        Axis axisY = new Axis().setHasLines(true).setHasSeparationLine(true).setName("");
                        ColumnChartData chartData = new ColumnChartData(columns);
                        chartData.setAxisXBottom(axisX);
                        chartData.setAxisYLeft(axisY);
                        chartView.setColumnChartData(chartData);
                        Viewport v = chartView.getMaximumViewport();//设置ｙ轴的长度
                        v.top = max[0] + 3;
                        chartView.setCurrentViewport(v);
                    }
                });
            }
        });
    }

    private void getYearStatistics() {
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                final int cycle = 3;
                long startTime, endTime;
                Calendar cS = Calendar.getInstance();
                cS.setTime(new Date());
                Calendar cE = Calendar.getInstance();
                cE.setTime(new Date());
                ArrayList<Column> columns = new ArrayList<>(cycle);
                ArrayList<SubcolumnValue> cValues;
                ArrayList<AxisValue> values = new ArrayList<>(cycle);
                long[] max = {0};

                long cur1;
                long cur2;
                cS.add(Calendar.YEAR, -cycle);
                cE.add(Calendar.YEAR, -cycle);
                for (int j = 0; j < cycle; j++) {
                    cS.add(Calendar.YEAR, 1);
                    cS.set(Calendar.MONTH, 0);
                    cS.set(Calendar.DATE, 1);
                    cS.set(Calendar.HOUR_OF_DAY, 0);
                    cS.set(Calendar.MINUTE, 0);
                    cS.set(Calendar.SECOND, 0);
                    cE.add(Calendar.YEAR, 1);
                    cE.set(Calendar.MONTH, 11);
                    cE.set(Calendar.DATE, cE.getActualMaximum(Calendar.DATE));
                    cE.set(Calendar.HOUR_OF_DAY, 23);
                    cE.set(Calendar.MINUTE, 59);
                    cE.set(Calendar.SECOND, 59);
                    startTime = cS.getTime().getTime();
                    endTime = cE.getTime().getTime();
                    cValues = new ArrayList<>(2);//每个子柱的集合
                    cur1 = BoxDatabase.getInstance(BoxApp.thisApp).getDeviceFaultDao()
                            .countFinishedRange(DateUtil.getDateLine(startTime), DateUtil.getDateLine(endTime));
                    cur2 = BoxDatabase.getInstance(BoxApp.thisApp).getMaintenanceRecordDao()
                            .countMaintenanceRecordsRange(DateUtil.getDateLine(startTime), DateUtil.getDateLine(endTime));
                    max[0] = max[0] > cur1 ? max[0] : cur1;
                    max[0] = max[0] > cur2 ? max[0] : cur2;
                    cValues.add(new SubcolumnValue(cur1, blue));
                    cValues.add(new SubcolumnValue(cur2, yellow));
                    values.add(new AxisValue(j).setLabel(DateUtil.getYear(endTime)));

                    columns.add(new Column(cValues).setHasLabelsOnlyForSelected(true));
                }
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        Axis axisX = new Axis().setValues(values).setName("");
                        Axis axisY = new Axis().setHasLines(true).setHasSeparationLine(true).setName("");
                        ColumnChartData chartData = new ColumnChartData(columns);
                        chartData.setAxisXBottom(axisX);
                        chartData.setAxisYLeft(axisY);
                        chartView.setColumnChartData(chartData);
                        Viewport v = chartView.getMaximumViewport();//设置ｙ轴的长度
                        v.top = max[0] + 3;
                        chartView.setCurrentViewport(v);
                    }
                });
            }
        });
    }
}

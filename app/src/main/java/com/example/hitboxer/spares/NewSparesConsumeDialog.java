package com.example.hitboxer.spares;

import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hitboxer.AsyncTask;
import com.example.hitboxer.BoxApp;
import com.example.hitboxer.R;
import com.example.hitboxer.model.Spares;
import com.example.hitboxer.model.SparesConsume;
import com.example.hitboxer.model.db.BoxDatabase;
import com.example.hitboxer.util.ViewUtil;
import com.example.hitboxer.view.LoadDialog;
import com.example.hitboxer.view.OnItemClickListener;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @Package: com.example.hitboxer.spares
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/8
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/8
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public class NewSparesConsumeDialog extends Dialog {
    private LoadDialog loadDialog;
    private TextView sparesModel, sparesName, sparesBrand;
    private ArrayList<Spares> spares = new ArrayList<>();
    private AtomicInteger page = new AtomicInteger();
    private Spares s;
    private long deviceId,deviceId1;
    private String sbmodel;
    private OnOkListener l;

    public NewSparesConsumeDialog(@NonNull Context context,long deviceId1,long deviceId,String sbmodel) {
        this(context, R.style.bottom_dialog_no_frame,null);
        this.deviceId = deviceId;//故障单的id
        this.sbmodel = sbmodel;
        this.deviceId1 = deviceId1;//设备的id

    }

    private NewSparesConsumeDialog(@NonNull Context context, int themeResId,String sbmodel1) {
        super(context, themeResId);
        sbmodel = sbmodel1;
        loadDialog = new LoadDialog(context);
        View layout = LayoutInflater.from(context).inflate(R.layout.dialog_new_spares_consume, null);
        setContentView(layout);
        sparesModel = layout.findViewById(R.id.tv_model);
        sparesName = layout.findViewById(R.id.et_name);
        sparesBrand = layout.findViewById(R.id.et_brand);
        TextView count = layout.findViewById(R.id.et_count);
        sparesModel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (ViewUtil.isFastDoubleClick()) return;
                getSpares();
            }
        });
        //在这里导入的新的故障单备品
        layout.findViewById(R.id.tv_ok).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (ViewUtil.isFastDoubleClick()) return;
                if (s == null) {
                    Toast.makeText(BoxApp.thisApp, "请选择备品", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (count.getText().toString().trim().isEmpty()) {
                    Toast.makeText(BoxApp.thisApp, "请填写消耗数量", Toast.LENGTH_SHORT).show();
                    return;
                }
                try {
                    Long.parseLong(count.getText().toString().trim());
                } catch (NumberFormatException n) {
                    Toast.makeText(BoxApp.thisApp, "请填写填写正确的数量", Toast.LENGTH_SHORT).show();
                    return;
                }
                SparesConsume consume = new SparesConsume();
                //这里的deviceId要等于设备的ID
                consume.deviceId1 = deviceId1;//设备的ID
                consume.deviceId = deviceId;//故障单的ID
                consume.sparesId = s.id;
                consume.name = s.name;
                consume.deviceModel = s.deviceModel;
                consume.brand = s.brand;
                consume.model = s.model;
                consume.partNo = s.partNo;
                consume.function = s.purpose;
                consume.count = Long.parseLong(count.getText().toString().trim());
                if (l == null) return;
                l.onOk(consume);
            }
        });
        getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        getWindow().setGravity(Gravity.BOTTOM);

    }

    private void getSpares() {
        loadDialog.show();
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                spares.clear();
                spares.addAll(BoxDatabase.getInstance(BoxApp.thisApp).getSparesDao().getSpares(sbmodel, page.getAndAdd(1) * 100, 100));

                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        if (!loadDialog.isShowing()) return;
                        loadDialog.dismiss();
                        PopupWindow[] window = {null};
                        OnItemClickListener l = new OnItemClickListener() {
                            @Override
                            public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                                window[0].dismiss();
                                s = spares.get(position);
                                sparesModel.setText(s.model);
                                sparesName.setText(s.name);
                                sparesBrand.setText(s.brand);
                            }
                        };
                        window[0] = createWindow(getContext(), spares, sparesModel.getWidth(), 600, l);
                        window[0].showAsDropDown(sparesModel, 200, 600);
                    }
                });
            }
        });
    }

    public static PopupWindow createWindow(Context context, ArrayList<Spares> spares, int width, int height, OnItemClickListener l) {
        RecyclerView rl = new RecyclerView(context);
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.MATCH_PARENT);
        rl.setLayoutParams(lp);
        rl.setLayoutManager(new LinearLayoutManager(context));
        SparesNoAdapter adapter = new SparesNoAdapter(spares);
        rl.setAdapter(adapter);
        rl.setMinimumWidth(100);
        PopupWindow window = new PopupWindow(rl, width, height);
        window.setBackgroundDrawable(context.getResources().getDrawable(R.drawable.rec_corner_3_fff, null));
        window.setElevation(10);
        window.setOutsideTouchable(true);
        adapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                l.onItemClick(adapter, v, position);
            }
        });

        return window;
    }

    public void setOnOkListener (OnOkListener l) {
        this.l = l;
    }

    public interface OnOkListener {
        void onOk (SparesConsume consume);
    }
}

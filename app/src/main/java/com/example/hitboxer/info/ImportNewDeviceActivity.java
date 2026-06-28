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
public class ImportNewDeviceActivity extends BoxActivity {
    private LoadDialog loadDialog;
    private EditText no, date, factoryNo;
    private TextView name, brand, model, producer, type, voltage;
    private ArrayList<Name> names = new ArrayList<>();
    private ArrayList<Brand> brands = new ArrayList<>();
    private ArrayList<Model> models = new ArrayList<>();
    private ArrayList<Producer> producers = new ArrayList<>();
    private ArrayList<Type> types = new ArrayList<>();
    private ArrayList<Voltage> voltages = new ArrayList<>();

    @Override
    protected int getLayoutId() {
        return R.layout.activity_import_new_device;
    }

    @Override
    protected void initView() {
        ((TextView) findViewById(R.id.tv_title)).setText("新增设备");
        findViewById(R.id.iv_back).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
        loadDialog = new LoadDialog(this);
        no = findViewById(R.id.et_no);
        date = findViewById(R.id.et_factory_date);
        factoryNo = findViewById(R.id.et_factory_no);
        name = findViewById(R.id.tv_name);
        brand = findViewById(R.id.tv_brand);
        model = findViewById(R.id.tv_model);
        producer = findViewById(R.id.tv_producer);
        type = findViewById(R.id.tv_type);
        voltage = findViewById(R.id.tv_vo);
        name.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                PopupWindow[] window = {null};
                OnItemClickListener l = new OnItemClickListener() {
                    @Override
                    public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                        window[0].dismiss();
                        name.setText(names.get(position).name);
                    }
                };
                window[0] = createWindow(view.getContext(), new NameInfoAdapter(names), name.getWidth(), 600, l);
                window[0].showAsDropDown(name, 0, 20);
            }
        });
        brand.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                PopupWindow[] window = {null};
                OnItemClickListener l = new OnItemClickListener() {
                    @Override
                    public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                        window[0].dismiss();
                        brand.setText(brands.get(position).name);
                    }
                };
                window[0] = createWindow(view.getContext(), new BrandInfoAdapter(brands), brand.getWidth(), 600, l);
                window[0].showAsDropDown(brand, 0, 20);
            }
        });
        model.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                PopupWindow[] window = {null};
                OnItemClickListener l = new OnItemClickListener() {
                    @Override
                    public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                        window[0].dismiss();
                        model.setText(models.get(position).name);
                    }
                };
                window[0] = createWindow(view.getContext(), new ModelInfoAdapter(models), model.getWidth(), 600, l);
                window[0].showAsDropDown(model, 0, 20);
            }
        });
        producer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                PopupWindow[] window = {null};
                OnItemClickListener l = new OnItemClickListener() {
                    @Override
                    public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                        window[0].dismiss();
                        producer.setText(producers.get(position).name);
                    }
                };
                window[0] = createWindow(view.getContext(), new ProducerInfoAdapter(producers), producer.getWidth(), 600, l);
                window[0].showAsDropDown(producer, 0, 20);
            }
        });
        type.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                PopupWindow[] window = {null};
                OnItemClickListener l = new OnItemClickListener() {
                    @Override
                    public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                        window[0].dismiss();
                        type.setText(types.get(position).name);
                    }
                };
                window[0] = createWindow(view.getContext(), new TypeInfoAdapter(types), type.getWidth(), 600, l);
                window[0].showAsDropDown(type, 0, 20);
            }
        });
        voltage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                PopupWindow[] window = {null};
                OnItemClickListener l = new OnItemClickListener() {
                    @Override
                    public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                        window[0].dismiss();
                        voltage.setText(voltages.get(position).name);
                    }
                };
                window[0] = createWindow(view.getContext(), new VoltageInfoAdapter(voltages), voltage.getWidth(), 600, l);
                window[0].showAsDropDown(voltage, 0, 20);
            }
        });
        findViewById(R.id.tv_cancel).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
        findViewById(R.id.tv_ok).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (isEmpty()) return;
                loadDialog.show();
                AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
                    @Override
                    public void run() {
                        DeviceInfo info = new DeviceInfo();
                        info.number = no.getText().toString().trim();
                        info.name = name.getText().toString().trim();
                        info.brand = brand.getText().toString().trim();
                        info.model = model.getText().toString().trim();
                        info.factoryDate = date.getText().toString().trim();
                        info.factoryNo = factoryNo.getText().toString().trim();
                        info.producer = producer.getText().toString().trim();
                        info.type = type.getText().toString().trim();
                        info.voltage = voltage.getText().toString().trim();
                        if (BoxDatabase.getInstance(BoxApp.thisApp).getDeviceInfoDao().hasDeviceInfo(info.number) == 1) {
                            new Handler(Looper.getMainLooper()).post(new Runnable() {
                                @Override
                                public void run() {
                                    loadDialog.dismiss();
                                    Toast.makeText(BoxApp.thisApp, "设备编号已存在", Toast.LENGTH_SHORT).show();
                                }
                            });
                            return;
                        }
                        BoxDatabase.getInstance(BoxApp.thisApp).getDeviceInfoDao().insertDeviceInfos(info);
                        new Handler(Looper.getMainLooper()).post(new Runnable() {
                            @Override
                            public void run() {
                                loadDialog.dismiss();
                                Toast.makeText(BoxApp.thisApp, "添加成功", Toast.LENGTH_SHORT).show();
                                onBackPressed();
                            }
                        });

                    }
                });
            }
        });
    }

    @Override
    protected void initData() {
        loadDialog.show();
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                names.addAll(BoxDatabase.getInstance(BoxApp.thisApp).getNameDao().getNames());
                brands.addAll(BoxDatabase.getInstance(BoxApp.thisApp).getBrandDao().getBrands());
                models.addAll(BoxDatabase.getInstance(BoxApp.thisApp).getModelDao().getModels());
                producers.addAll(BoxDatabase.getInstance(BoxApp.thisApp).getProducerDao().getProducers());
                types.addAll(BoxDatabase.getInstance(BoxApp.thisApp).getTypeDao().getTypes());
                voltages.addAll(BoxDatabase.getInstance(BoxApp.thisApp).getVoltageDao().getVoltages());
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        loadDialog.dismiss();
                    }
                });
            }
        });
    }

    @Override
    protected void reload() {

    }

    private boolean isEmpty() {
        if (no.getText().toString().trim().isEmpty()) {
            Toast.makeText(BoxApp.thisApp, "请填写设备编号", Toast.LENGTH_SHORT).show();
            return true;
        }
        if (name.getText().toString().trim().isEmpty()) {
            Toast.makeText(BoxApp.thisApp, "请填写设备名称", Toast.LENGTH_SHORT).show();
            return true;
        }
        if (brand.getText().toString().trim().isEmpty()) {
            Toast.makeText(BoxApp.thisApp, "请填写设备品牌", Toast.LENGTH_SHORT).show();
            return true;
        }
        if (model.getText().toString().trim().isEmpty()) {
            Toast.makeText(BoxApp.thisApp, "请填写设备型号", Toast.LENGTH_SHORT).show();
            return true;
        }
        if (date.getText().toString().trim().isEmpty()) {
            Toast.makeText(BoxApp.thisApp, "请填写出厂日期", Toast.LENGTH_SHORT).show();
            return true;
        }
        if (factoryNo.getText().toString().trim().isEmpty()) {
            Toast.makeText(BoxApp.thisApp, "请填写出厂编号", Toast.LENGTH_SHORT).show();
            return true;
        }
        if (producer.getText().toString().trim().isEmpty()) {
            Toast.makeText(BoxApp.thisApp, "请填写设备产地", Toast.LENGTH_SHORT).show();
            return true;
        }
        if (type.getText().toString().trim().isEmpty()) {
            Toast.makeText(BoxApp.thisApp, "请填写设备类型", Toast.LENGTH_SHORT).show();
            return true;
        }
        if (voltage.getText().toString().trim().isEmpty()) {
            Toast.makeText(BoxApp.thisApp, "请填写设备电压", Toast.LENGTH_SHORT).show();
            return true;
        }

        return false;
    }

    public PopupWindow createWindow(Context context, BaseInfoAdapter adapter, int width, int height, OnItemClickListener l) {
        RecyclerView rl = new RecyclerView(context);
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.MATCH_PARENT);
        rl.setLayoutParams(lp);
        rl.setLayoutManager(new LinearLayoutManager(context));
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
}

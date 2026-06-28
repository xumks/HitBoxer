package com.example.hitboxer.info;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hitboxer.AsyncTask;
import com.example.hitboxer.BoxApp;
import com.example.hitboxer.BoxFragment;
import com.example.hitboxer.R;
import com.example.hitboxer.model.Brand;
import com.example.hitboxer.model.Model;
import com.example.hitboxer.model.Name;
import com.example.hitboxer.model.Producer;
import com.example.hitboxer.model.Type;
import com.example.hitboxer.model.Voltage;
import com.example.hitboxer.model.db.BoxDatabase;
import com.example.hitboxer.util.ViewUtil;
import com.example.hitboxer.view.OnItemClickListener;
import com.example.hitboxer.view.TipDialog;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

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
public class BaseInfoFragment extends BoxFragment {
    private SmartRefreshLayout refreshLayout;
    private BaseInfoAdapter adapter;
    private ArrayList<Type> types = new ArrayList<>();
    private ArrayList<Name> names = new ArrayList<>();
    private ArrayList<Brand> brands = new ArrayList<>();
    private ArrayList<Model> models = new ArrayList<>();
    private ArrayList<Producer> producers = new ArrayList<>();
    private ArrayList<Voltage> voltages = new ArrayList<>();
    private AtomicInteger page = new AtomicInteger();
    private int position;

    public BaseInfoFragment(int position) {
        this.position = position;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View layout = inflater.inflate(R.layout.fragment_base_info, container, false);
        refreshLayout = layout.findViewById(R.id.refresh);
        refreshLayout.setOnRefreshListener(new OnRefreshListener() {
            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                page.set(0);
                loadData();
            }
        });
        refreshLayout.setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                loadData();
            }
        });
        FloatingActionButton addBtn = layout.findViewById(R.id.btn_add);
        RecyclerView rlView = layout.findViewById(R.id.rl_list);
        rlView.setLayoutManager(new LinearLayoutManager(getContext()));
        if (position == 0) {
            adapter = new TypeInfoAdapter(types);
            adapter.setOnItemClickListener(new OnItemClickListener() {
                @Override
                public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                    TipDialog dialog = new TipDialog(getContext()).setContent("您确定要删除这个选项吗？");
                    dialog.setOkListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            if (ViewUtil.isFastDoubleClick()) return;
                            dialog.dismiss();
                            Type t = types.get(position);
                            types.remove(t);
                            adapter.notifyItemRemoved(position);
                            AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
                                @Override
                                public void run() {
                                    BoxDatabase.getInstance(BoxApp.thisApp).getTypeDao().deleteTypes(t);
                                }
                            });
                        }
                    });
                    dialog.show();
                }
            });
            addBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    NewBaseInfoDialog dialog = new NewBaseInfoDialog(view.getContext()).setMyTitle("新增设备类型");
                    dialog.setOkListener(new NewBaseInfoDialog.OnOkListener() {
                        @Override
                        public void onOk(String name) {
                            if (ViewUtil.isFastDoubleClick()) return;
                            if (name.isEmpty()) {
                                Toast.makeText(BoxApp.thisApp, "请填写名称", Toast.LENGTH_SHORT).show();
                                return;
                            }
                            dialog.dismiss();
                            AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
                                @Override
                                public void run() {
                                    BoxDatabase.getInstance(BoxApp.thisApp).getTypeDao().insertTypes(new Type(name));
                                    Type t = BoxDatabase.getInstance(BoxApp.thisApp).getTypeDao().getLastType();
                                    if (t == null) return;
                                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                                        @Override
                                        public void run() {
                                            types.add(t);
                                            adapter.notifyItemInserted(types.size() - 1);
                                        }
                                    });
                                }
                            });

                        }
                    });
                    dialog.show();
                }
            });
        } else if (position == 1) {
            adapter = new NameInfoAdapter(names);
            adapter.setOnItemClickListener(new OnItemClickListener() {
                @Override
                public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                    TipDialog dialog = new TipDialog(getContext()).setContent("您确定要删除这个选项吗？");
                    dialog.setOkListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            if (ViewUtil.isFastDoubleClick()) return;
                            dialog.dismiss();
                            Name n = names.get(position);
                            names.remove(n);
                            adapter.notifyItemRemoved(position);
                            AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
                                @Override
                                public void run() {
                                    BoxDatabase.getInstance(BoxApp.thisApp).getNameDao().deleteNames(n);
                                }
                            });
                        }
                    });
                    dialog.show();
                }
            });
            addBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    NewBaseInfoDialog dialog = new NewBaseInfoDialog(view.getContext()).setMyTitle("新增设备名称");
                    dialog.setOkListener(new NewBaseInfoDialog.OnOkListener() {
                        @Override
                        public void onOk(String name) {
                            if (ViewUtil.isFastDoubleClick()) return;
                            if (name.isEmpty()) {
                                Toast.makeText(BoxApp.thisApp, "请填写名称", Toast.LENGTH_SHORT).show();
                                return;
                            }
                            dialog.dismiss();
                            AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
                                @Override
                                public void run() {
                                    BoxDatabase.getInstance(BoxApp.thisApp).getNameDao().insertNames(new Name(name));
                                    Name n = BoxDatabase.getInstance(BoxApp.thisApp).getNameDao().getLastName();
                                    if (n == null) return;
                                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                                        @Override
                                        public void run() {
                                            names.add(n);
                                            adapter.notifyItemInserted(names.size() - 1);
                                        }
                                    });
                                }
                            });

                        }
                    });
                    dialog.show();
                }
            });
        } else if (position == 2) {
            adapter = new BrandInfoAdapter(brands);
            adapter.setOnItemClickListener(new OnItemClickListener() {
                @Override
                public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                    TipDialog dialog = new TipDialog(getContext()).setContent("您确定要删除这个选项吗？");
                    dialog.setOkListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            if (ViewUtil.isFastDoubleClick()) return;
                            dialog.dismiss();
                            Brand b = brands.get(position);
                            brands.remove(b);
                            adapter.notifyItemRemoved(position);
                            AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
                                @Override
                                public void run() {
                                    BoxDatabase.getInstance(BoxApp.thisApp).getBrandDao().deleteBrands(b);
                                }
                            });
                        }
                    });
                    dialog.show();
                }
            });
            addBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    NewBaseInfoDialog dialog = new NewBaseInfoDialog(view.getContext()).setMyTitle("新增设备品牌");
                    dialog.setOkListener(new NewBaseInfoDialog.OnOkListener() {
                        @Override
                        public void onOk(String name) {
                            if (ViewUtil.isFastDoubleClick()) return;
                            if (name.isEmpty()) {
                                Toast.makeText(BoxApp.thisApp, "请填写名称", Toast.LENGTH_SHORT).show();
                                return;
                            }
                            dialog.dismiss();
                            AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
                                @Override
                                public void run() {
                                    BoxDatabase.getInstance(BoxApp.thisApp).getBrandDao().insertBrands(new Brand(name));
                                    Brand b = BoxDatabase.getInstance(BoxApp.thisApp).getBrandDao().getLastBrand();
                                    if (b == null) return;
                                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                                        @Override
                                        public void run() {
                                            brands.add(b);
                                            adapter.notifyItemInserted(brands.size() - 1);
                                        }
                                    });
                                }
                            });

                        }
                    });
                    dialog.show();
                }
            });
        } else if (position == 3) {
            adapter = new ModelInfoAdapter(models);
            adapter.setOnItemClickListener(new OnItemClickListener() {
                @Override
                public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                    TipDialog dialog = new TipDialog(getContext()).setContent("您确定要删除这个选项吗？");
                    dialog.setOkListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            if (ViewUtil.isFastDoubleClick()) return;
                            dialog.dismiss();
                            Model m = models.get(position);
                            models.remove(m);
                            adapter.notifyItemRemoved(position);
                            AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
                                @Override
                                public void run() {
                                    BoxDatabase.getInstance(BoxApp.thisApp).getModelDao().deleteModels(m);
                                }
                            });
                        }
                    });
                    dialog.show();
                }
            });
            addBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    NewBaseInfoDialog dialog = new NewBaseInfoDialog(view.getContext()).setMyTitle("新增设备型号");
                    dialog.setOkListener(new NewBaseInfoDialog.OnOkListener() {
                        @Override
                        public void onOk(String name) {
                            if (ViewUtil.isFastDoubleClick()) return;
                            if (name.isEmpty()) {
                                Toast.makeText(BoxApp.thisApp, "请填写名称", Toast.LENGTH_SHORT).show();
                                return;
                            }
                            dialog.dismiss();
                            AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
                                @Override
                                public void run() {
                                    BoxDatabase.getInstance(BoxApp.thisApp).getModelDao().insertModels(new Model(name));
                                    Model m = BoxDatabase.getInstance(BoxApp.thisApp).getModelDao().getLastModel();
                                    if (m == null) return;
                                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                                        @Override
                                        public void run() {
                                            models.add(m);
                                            adapter.notifyItemInserted(models.size() - 1);
                                        }
                                    });
                                }
                            });

                        }
                    });
                    dialog.show();
                }
            });
        } else if (position == 4) {
            adapter = new ProducerInfoAdapter(producers);
            adapter.setOnItemClickListener(new OnItemClickListener() {
                @Override
                public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                    TipDialog dialog = new TipDialog(getContext()).setContent("您确定要删除这个选项吗？");
                    dialog.setOkListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            if (ViewUtil.isFastDoubleClick()) return;
                            dialog.dismiss();
                            Producer p = producers.get(position);
                            producers.remove(p);
                            adapter.notifyItemRemoved(position);
                            AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
                                @Override
                                public void run() {
                                    BoxDatabase.getInstance(BoxApp.thisApp).getProducerDao().deleteProducers(p);
                                }
                            });
                        }
                    });
                    dialog.show();
                }
            });
            addBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    NewBaseInfoDialog dialog = new NewBaseInfoDialog(view.getContext()).setMyTitle("新增设备产地");
                    dialog.setOkListener(new NewBaseInfoDialog.OnOkListener() {
                        @Override
                        public void onOk(String name) {
                            if (ViewUtil.isFastDoubleClick()) return;
                            if (name.isEmpty()) {
                                Toast.makeText(BoxApp.thisApp, "请填写名称", Toast.LENGTH_SHORT).show();
                                return;
                            }
                            dialog.dismiss();
                            AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
                                @Override
                                public void run() {
                                    BoxDatabase.getInstance(BoxApp.thisApp).getProducerDao().insertProducers(new Producer(name));
                                    Producer p = BoxDatabase.getInstance(BoxApp.thisApp).getProducerDao().getLastProducer();
                                    if (p == null) return;
                                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                                        @Override
                                        public void run() {
                                            producers.add(p);
                                            adapter.notifyItemInserted(producers.size() - 1);
                                        }
                                    });
                                }
                            });

                        }
                    });
                    dialog.show();
                }
            });
        } else if (position == 5) {
            adapter = new VoltageInfoAdapter(voltages);
            adapter.setOnItemClickListener(new OnItemClickListener() {
                @Override
                public void onItemClick(RecyclerView.Adapter adapter, View v, int position) {
                    TipDialog dialog = new TipDialog(getContext()).setContent("您确定要删除这个选项吗？");
                    dialog.setOkListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            if (ViewUtil.isFastDoubleClick()) return;
                            dialog.dismiss();
                            Voltage v = voltages.get(position);
                            voltages.remove(v);
                            adapter.notifyItemRemoved(position);
                            AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
                                @Override
                                public void run() {
                                    BoxDatabase.getInstance(BoxApp.thisApp).getVoltageDao().deleteVoltages(v);
                                }
                            });
                        }
                    });
                    dialog.show();
                }
            });
            addBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    NewBaseInfoDialog dialog = new NewBaseInfoDialog(view.getContext()).setMyTitle("新增设备电压");
                    dialog.setOkListener(new NewBaseInfoDialog.OnOkListener() {
                        @Override
                        public void onOk(String name) {
                            if (ViewUtil.isFastDoubleClick()) return;
                            if (name.isEmpty()) {
                                Toast.makeText(BoxApp.thisApp, "请填写名称", Toast.LENGTH_SHORT).show();
                                return;
                            }
                            dialog.dismiss();
                            AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
                                @Override
                                public void run() {
                                    BoxDatabase.getInstance(BoxApp.thisApp).getVoltageDao().insertVoltages(new Voltage(name));
                                    Voltage v = BoxDatabase.getInstance(BoxApp.thisApp).getVoltageDao().getLastVoltage();
                                    if (v == null) return;
                                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                                        @Override
                                        public void run() {
                                            voltages.add(v);
                                            adapter.notifyItemInserted(voltages.size() - 1);
                                        }
                                    });
                                }
                            });

                        }
                    });
                    dialog.show();
                }
            });
        }
        rlView.setAdapter(adapter);
        refreshLayout.autoRefresh();
        return layout;
    }

    @Override
    protected void reload() {

    }

    private void loadData () {
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                if (position == 0) {
                    List<Type> t = BoxDatabase.getInstance(BoxApp.thisApp).getTypeDao().getTypes(page.getAndAdd(1) * 20,  20);
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        @Override
                        public void run() {
                            if (page.get() == 1) {
                                refreshLayout.finishRefresh();
                                types.clear();
                                types.addAll(t);
                                adapter.notifyDataSetChanged();
                            } else if (t.isEmpty()) {
                                refreshLayout.finishLoadMoreWithNoMoreData();
                            } else {
                                refreshLayout.finishLoadMore();
                                types.addAll(t);
                                adapter.notifyDataSetChanged();
                            }
                        }
                    });
                } else if (position == 1) {
                    List<Name> n = BoxDatabase.getInstance(BoxApp.thisApp).getNameDao().getNames(page.getAndAdd(1) * 20,  20);
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        @Override
                        public void run() {
                            if (page.get() == 1) {
                                refreshLayout.finishRefresh();
                                names.clear();
                                names.addAll(n);
                                adapter.notifyDataSetChanged();
                            } else if (n.isEmpty()) {
                                refreshLayout.finishLoadMoreWithNoMoreData();
                            } else {
                                refreshLayout.finishLoadMore();
                                names.addAll(n);
                                adapter.notifyDataSetChanged();
                            }
                        }
                    });
                } else if (position == 2) {
                    List<Brand> b = BoxDatabase.getInstance(BoxApp.thisApp).getBrandDao().getBrands(page.getAndAdd(1) * 20,  20);
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        @Override
                        public void run() {
                            if (page.get() == 1) {
                                refreshLayout.finishRefresh();
                                brands.clear();
                                brands.addAll(b);
                                adapter.notifyDataSetChanged();
                            }  else if (b.isEmpty()) {
                                refreshLayout.finishLoadMoreWithNoMoreData();
                            } else {
                                refreshLayout.finishLoadMore();
                                brands.addAll(b);
                                adapter.notifyDataSetChanged();
                            }
                        }
                    });
                } else if (position == 3) {
                    List<Model> m = BoxDatabase.getInstance(BoxApp.thisApp).getModelDao().getModels(page.getAndAdd(1) * 20,  20);
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        @Override
                        public void run() {
                            if (page.get() == 1) {
                                refreshLayout.finishRefresh();
                                models.clear();
                                models.addAll(m);
                                adapter.notifyDataSetChanged();
                            } else if (m.isEmpty()) {
                                refreshLayout.finishLoadMoreWithNoMoreData();
                            } else {
                                refreshLayout.finishLoadMore();
                                models.addAll(m);
                                adapter.notifyDataSetChanged();
                            }
                        }
                    });
                } else if (position == 4) {
                    List<Producer> p = BoxDatabase.getInstance(BoxApp.thisApp).getProducerDao().getProducers(page.getAndAdd(1) * 20,  20);
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        @Override
                        public void run() {
                            if (page.get() == 1) {
                                refreshLayout.finishRefresh();
                                producers.clear();
                                producers.addAll(p);
                                adapter.notifyDataSetChanged();
                            } else if (p.isEmpty()) {
                                refreshLayout.finishLoadMoreWithNoMoreData();
                            } else {
                                refreshLayout.finishLoadMore();
                                producers.addAll(p);
                                adapter.notifyDataSetChanged();
                            }
                        }
                    });
                } else if (position == 5) {
                    List<Voltage> v = BoxDatabase.getInstance(BoxApp.thisApp).getVoltageDao().getVoltages(page.getAndAdd(1) * 20,  20);
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        @Override
                        public void run() {
                            if (page.get() == 1) {
                                refreshLayout.finishRefresh();
                                voltages.clear();
                                voltages.addAll(v);
                                adapter.notifyDataSetChanged();
                            } else if (v.isEmpty()) {
                                refreshLayout.finishLoadMoreWithNoMoreData();
                            } else {
                                refreshLayout.finishLoadMore();
                                voltages.addAll(v);
                                adapter.notifyDataSetChanged();
                            }

                        }
                    });
                }
            }
        });
    }
}

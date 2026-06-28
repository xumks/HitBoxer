package com.example.hitboxer.spares;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.hitboxer.AsyncTask;
import com.example.hitboxer.BoxApp;
import com.example.hitboxer.BoxFragment;
import com.example.hitboxer.R;
import com.example.hitboxer.maintain.RepairReportFragment;
import com.example.hitboxer.model.DeviceInfo;
import com.example.hitboxer.model.Spares;
import com.example.hitboxer.model.db.BoxDatabase;
import com.example.hitboxer.util.ViewUtil;
import com.example.hitboxer.view.CustomCompressEngine;
import com.example.hitboxer.view.GlideEngine;
import com.example.hitboxer.view.LoadDialog;
import com.example.hitboxer.view.OnItemClickListener;
import com.luck.picture.lib.basic.PictureSelector;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnCameraInterceptListener;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;
import com.luck.picture.lib.permissions.PermissionChecker;
import com.luck.picture.lib.permissions.PermissionConfig;
import com.luck.picture.lib.permissions.PermissionResultCallback;
import com.luck.picture.lib.style.PictureSelectorStyle;
import com.luck.picture.lib.style.SelectMainStyle;
import com.luck.picture.lib.utils.MediaStoreUtils;

import java.util.ArrayList;

/**
 * @Package: com.example.hitboxer.spares
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/7
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/7
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public class SparesMaterialFragment extends BoxFragment {

    private LoadDialog loadDialog;
    private TextView  no,model;
    private ArrayList<DeviceInfo> infos = new ArrayList<>();
    private DeviceInfo device;
    private ActivityResultLauncher<Intent> launcher;
    private String imgPath = "";
    //private static final int REQUEST_EXTERNAL_STORAGE = 1;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        launcher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
            @Override
            public void onActivityResult(ActivityResult result) {
                if (result.getResultCode() != Activity.RESULT_OK) return;
                Log.i("chuangke", result.getData().getData().toString());
            }
        });

       // verifyStoragePermissions(getActivity());

    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        launcher.unregister();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View layout = inflater.inflate(R.layout.fragment_spares_material, container, false);
        loadDialog = new LoadDialog(getContext());
        no = layout.findViewById(R.id.tv_no);
        model = layout.findViewById(R.id.et_model);
        EditText name = layout.findViewById(R.id.et_spares_name);
        EditText brand = layout.findViewById(R.id.et_spares_brand);
        EditText sparesM = layout.findViewById(R.id.et_spares_model);
        EditText partNo = layout.findViewById(R.id.et_part_no);
        EditText function = layout.findViewById(R.id.et_function);
        no.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getDevices();
            }
        });

        ImageView imageView =  layout.findViewById(R.id.iv);
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final int white = getResources().getColor(R.color.white);
                PictureSelectorStyle selectorStyle = new PictureSelectorStyle();
                SelectMainStyle style = new SelectMainStyle();
                style.setMainListBackgroundColor(white);
                selectorStyle.setSelectMainStyle(style);

                PictureSelector.create(getActivity())
                        .openGallery(SelectMimeType.ofImage())//全部.PictureMimeType.ofAll()、图片.ofImage()、视频.ofVideo()、音频.ofAudio()
                        .setImageEngine(GlideEngine.createGlideEngine())
                        .setCompressEngine(CustomCompressEngine.createCompressEngine())
                        .setSelectorUIStyle(selectorStyle)
                        .setMaxSelectNum(1)// 最大图片选择数量 int
                        .setMinSelectNum(1)// 最小选择数量 int
                        .setImageSpanCount(4)// 每行显示个数 int
                        //.setFilterMaxFileSize(1024 * 2)
                        .isOpenClickSound(true)
                        .setCameraInterceptListener(new OnCameraInterceptListener() {
                            @Override
                            public void openCamera(Fragment fragment, int cameraMode, int requestCode) {
                                if (ViewUtil.isFastDoubleClick()) return;
                                PermissionChecker.getInstance().requestPermissions(fragment, PermissionConfig.CAMERA, new PermissionResultCallback() {
                                    @Override
                                    public void onGranted() {
                                        startCameraImageCapture(getActivity(), fragment, requestCode);
                                    }

                                    @Override
                                    public void onDenied() {
                                    }
                                });
                            }
                        })
                        .forResult(new OnResultCallbackListener<LocalMedia>() {
                            @Override
                            public void onResult(ArrayList<LocalMedia> result) {
                                if (result == null || result.size() == 0) return;
                                imgPath = result.get(0).getCompressPath();
                                Glide.with(getActivity()).load(imgPath).placeholder(R.mipmap.icon_photo_add).into(imageView);
                            }

                            @Override
                            public void onCancel() {

                            }
                        });
            }
        });
        layout.findViewById(R.id.tv_ok).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (ViewUtil.isFastDoubleClick()) return;
                if (device == null) {
                    Toast.makeText(BoxApp.thisApp, "请选择设备", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (name.getText().toString().trim().isEmpty()) {
                    Toast.makeText(BoxApp.thisApp, "请填写备品名称", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (brand.getText().toString().trim().isEmpty()) {
                    Toast.makeText(BoxApp.thisApp, "请填写备品品牌", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (sparesM.getText().toString().trim().isEmpty()) {
                    Toast.makeText(BoxApp.thisApp, "请填写备品型号", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (partNo.getText().toString().trim().isEmpty()) {
                    Toast.makeText(BoxApp.thisApp, "请填写公司料号", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (function.getText().toString().trim().isEmpty()) {
                    Toast.makeText(BoxApp.thisApp, "请填写备品功能", Toast.LENGTH_SHORT).show();
                    return;
                }
                loadDialog.show();
                AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
                    @Override
                    public void run() {
                        Spares spares = new Spares();
                        spares.deviceModel = device.model;
                        spares.name = name.getText().toString().trim();
                        spares.brand = brand.getText().toString().trim();
                        spares.model = sparesM.getText().toString().trim();
                        spares.partNo = partNo.getText().toString().trim();
                        spares.purpose = function.getText().toString().trim();
                        spares.img = imgPath;
                        BoxDatabase.getInstance(BoxApp.thisApp).getSparesDao().insertSpares(spares);
                        new Handler(Looper.getMainLooper()).post(new Runnable() {
                            @Override
                            public void run() {
                                name.setText("");
                                brand.setText("");
                                sparesM.setText("");
                                partNo.setText("");
                                function.setText("");
                                Toast.makeText(BoxApp.thisApp, "添加成功", Toast.LENGTH_SHORT).show();
                                loadDialog.dismiss();
                            }
                        });
                    }
                });

            }
        });
        return layout;
    }

    @Override
    protected void reload() {

    }

    private void getDevices() {
        loadDialog.show();
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                infos.clear();
                infos.addAll(BoxDatabase.getInstance(BoxApp.thisApp).getDeviceInfoDao().getDeviceInfos());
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
                                device = infos.get(position);
                                no.setText(device.number);
                                model.setText(device.model);
                            }
                        };
                        window[0] = RepairReportFragment.createWindow(getContext(), infos, no.getWidth(), 900, l);
                        window[0].showAsDropDown(no, 0, 20);
                    }
                });
            }
        });
    }

    public static void startCameraImageCapture(FragmentActivity activity, Fragment fragment, int requestCode) {
        PictureSelectionConfig config = PictureSelectionConfig.getInstance();
        Uri imageUri = MediaStoreUtils.createCameraOutImageUri(activity, config);
        if (imageUri != null) {
            Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            if (config.isCameraAroundState) {
                cameraIntent.putExtra(PictureConfig.CAMERA_FACING, PictureConfig.CAMERA_BEFORE);
            }
            cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT, imageUri);
            activity.startActivityFromFragment(fragment, cameraIntent, requestCode);
        }
    }



}

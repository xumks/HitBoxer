package com.example.hitboxer.maintain;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

import com.bumptech.glide.Glide;
import com.example.hitboxer.BoxApp;
import com.example.hitboxer.R;
import com.example.hitboxer.spares.NewSparesConsumeDialog;
import com.example.hitboxer.spares.SparesMaterialFragment;
import com.example.hitboxer.util.ViewUtil;
import com.example.hitboxer.view.CustomCompressEngine;
import com.example.hitboxer.view.GlideEngine;
import com.luck.picture.lib.basic.PictureSelector;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnCameraInterceptListener;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;
import com.luck.picture.lib.permissions.PermissionChecker;
import com.luck.picture.lib.permissions.PermissionConfig;
import com.luck.picture.lib.permissions.PermissionResultCallback;
import com.luck.picture.lib.style.PictureSelectorStyle;
import com.luck.picture.lib.style.SelectMainStyle;

import java.util.ArrayList;

/**
 * @Package: com.example.hitboxer.maintain
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/8
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/8
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public class NewStepDialog extends Dialog {

    private OnOkListener l;

    public NewStepDialog(@NonNull Context context) {
        this(context, R.style.bottom_dialog_no_frame);
    }

    public void setOnOkListener (OnOkListener l) {
        this.l = l;
    }

    public NewStepDialog(@NonNull Context context, int themeResId) {
        super(context, themeResId);
        View layout = LayoutInflater.from(context).inflate(R.layout.dialog_new_step, null);
        setContentView(layout);
        EditText content = layout.findViewById(R.id.et_content);
        ImageView imageView =  layout.findViewById(R.id.iv);
        String[] path = {""};
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final int white = Color.WHITE;
                PictureSelectorStyle selectorStyle = new PictureSelectorStyle();
                SelectMainStyle style = new SelectMainStyle();
                style.setMainListBackgroundColor(white);
                selectorStyle.setSelectMainStyle(style);
                PictureSelector.create(context)
                        .openGallery(SelectMimeType.ofImage())
                        .setImageEngine(GlideEngine.createGlideEngine())
                        .setCompressEngine(CustomCompressEngine.createCompressEngine())
                        .setSelectorUIStyle(selectorStyle)
                        .setMaxSelectNum(1)
                        .setMinSelectNum(1)
                        .setImageSpanCount(4)
                       // .setFilterMaxFileSize(1024 * 2)
                        .isOpenClickSound(true)
                        .setCameraInterceptListener(new OnCameraInterceptListener() {
                            @Override
                            public void openCamera(Fragment fragment, int cameraMode, int requestCode) {
                                if (ViewUtil.isFastDoubleClick()) return;
                                PermissionChecker.getInstance().requestPermissions(fragment, PermissionConfig.CAMERA, new PermissionResultCallback() {
                                    @Override
                                    public void onGranted() {
                                        SparesMaterialFragment.startCameraImageCapture((FragmentActivity)context, fragment, requestCode);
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
                                path[0] = result.get(0).getCompressPath();
                                Glide.with(context).load(path[0]).placeholder(R.mipmap.icon_photo_add).into(imageView);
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
                if (content.getText().toString().trim().isEmpty()) {
                    Toast.makeText(BoxApp.thisApp, "请填写维修内容", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (l == null) return;
                l.onOk(content.getText().toString().trim(), path[0]);
            }
        });
        getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        getWindow().setGravity(Gravity.BOTTOM);
    }

    public interface OnOkListener {
        void onOk (String content, String imgPath);
    }
}

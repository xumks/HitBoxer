package com.example.hitboxer.view;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;

import com.example.hitboxer.util.BitmapUtil;
import com.example.hitboxer.util.ViewUtil;
import com.luck.picture.lib.engine.CompressEngine;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnCallbackListener;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

/**
 * @Package: com.ldartj.common.imageengine
 * @ClassName: CustomCompressEngine
 * @Description:
 * @Author: 创客软件工作室
 * @CreateDate: 2022/3/14 16:40
 * @UpdateUser: 更新者
 * @UpdateDate: 2022/3/14 16:40
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public class CustomCompressEngine implements CompressEngine {

    @Override
    public void onStartCompress(Context context, ArrayList<LocalMedia> list, OnCallbackListener<ArrayList<LocalMedia>> listener) {
        if (ViewUtil.isFastDoubleClick() || list == null || list.isEmpty()) return;
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                File dir = new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), "upload");
                if (!dir.exists()) {
                    if (!dir.mkdirs()) {
                        new Handler(Looper.getMainLooper()).post(new Runnable() {
                            @Override
                            public void run() {
                                listener.onCall(new ArrayList<>(0));
                            }
                        });
                        return;
                    }
                }
                ArrayList<LocalMedia> destMedias = new ArrayList<>(list.size());
                FileOutputStream output;
                File destFile;
                try {
                    for (LocalMedia media : list) {
                        destFile = new File(dir, media.getFileName());
                        output = new FileOutputStream(destFile);
                        Bitmap bitmap = BitmapUtil.decodeSampledBitmapFromFile(media.getRealPath(), 600, 600);
                        int degree = BitmapUtil.readPictureDegree(media.getRealPath()); //读取照片旋转角度
                        if (bitmap == null) {
                            Uri rootUri;
                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                                rootUri = MediaStore.Images.Media.getContentUri(MediaStore.VOLUME_EXTERNAL);
                            } else {
                                rootUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                            }
                            ContentResolver resolver = context.getContentResolver();
                            Cursor cursor = resolver.query(rootUri, new String[]{MediaStore.Images.Media._ID}, MediaStore.Images.Media.DISPLAY_NAME + "=?", new String[]{media.getFileName()}, null);
                            if (cursor != null && cursor.moveToFirst()) {
                                try {
                                    bitmap = BitmapUtil.decodeSampledBitmapFromFile(resolver.openFileDescriptor(ContentUris.withAppendedId(rootUri,
                                            cursor.getLong(0)), "r").getFileDescriptor(), 600, 600);
                                    degree = BitmapUtil.readPictureDegree(resolver, ContentUris.withAppendedId(rootUri, cursor.getLong(0)));//读取照片旋转角度
                                } catch (FileNotFoundException e) {

                                }
                                cursor.close();
                            }
                        }
                        if (bitmap == null) {
                            new Handler(Looper.getMainLooper()).post(new Runnable() {
                                @Override
                                public void run() {
                                    listener.onCall(new ArrayList<>(0));
                                }
                            });
                            return;
                        }
                        if (degree != 0) {
                            bitmap = BitmapUtil.rotatingBitmap(degree, bitmap);//旋转照片角度为 degree=0
                        }
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, output);
                        output.close();
                        media.setCompressPath(destFile.getAbsolutePath());
                        bitmap.recycle();
                        destMedias.add(media);
                    }
                } catch (IOException e) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        @Override
                        public void run() {
                            listener.onCall(new ArrayList<>(0));
                        }
                    });
                    return;
                }
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        listener.onCall(destMedias);
                    }
                });
            }
        });
    }

    private static CustomCompressEngine instance;

    private CustomCompressEngine() {
    }

    public static CustomCompressEngine createCompressEngine() {
        if (null == instance) {
            synchronized (CustomCompressEngine.class) {
                if (null == instance) {
                    instance = new CustomCompressEngine();
                }
            }
        }
        return instance;
    }
}

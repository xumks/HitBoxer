package com.example.hitboxer.util;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;

import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/**
 * @Package: com.ldartj.common.util
 * @ClassName: BitmapUtil
 * @Description:
 * @Author: 创客软件工作室
 * @CreateDate: 2022/3/14 17:01
 * @UpdateUser: 更新者
 * @UpdateDate: 2022/3/14 17:01
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
public final class BitmapUtil {

    public static Bitmap decodeSampledBitmapFromFile(String filePath, int reqWidth, int reqHeight) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(filePath, options);
        if (options.mCancel || options.outWidth == -1 || options.outHeight == -1) {
            return null;
        }
        options.inSampleSize = computeInSampleSize(options, reqWidth, reqHeight);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(filePath, options);
    }

    public static Bitmap decodeSampledBitmapFromFile(FileDescriptor fd, int reqWidth, int reqHeight) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFileDescriptor(fd, null, options);
        if (options.mCancel || options.outWidth == -1 || options.outHeight == -1) {
            return null;
        }
        options.inSampleSize = computeInSampleSize(options, reqWidth, reqHeight);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFileDescriptor(fd, null, options);
    }

    public static int computeInSampleSize(BitmapFactory.Options options, final int reqWidth, final int reqHeight) {
        return computeInSampleSize(options.outWidth, options.outHeight, reqWidth, reqHeight);
    }

    public static int computeInSampleSize(final int outWidth, final int outHeight, final int reqWidth, final int reqHeight) {
        int inSampleSize = 1;
        if (outHeight > reqHeight || outWidth > reqWidth) {
            final int halfHeight = outHeight / 2;
            final int halfWidth = outWidth / 2;

            for (int i = 0; i < 29 && ((halfHeight / inSampleSize) >= reqHeight && (halfWidth / inSampleSize) >= reqWidth); i++) {
                inSampleSize *= 2;
            }
        }
        return inSampleSize;
    }

    /**
     * 读取照片旋转角度
     *
     * @param path
     * @return 角度
     */
    public static int readPictureDegree(String path) {
        int degree = 0;
        if (TextUtils.isEmpty(path)) return degree;

        try {
            ExifInterface exif = new ExifInterface(path);
            int orientation = exif.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL);
            switch (orientation) {
                case ExifInterface.ORIENTATION_ROTATE_90:
                    degree = 90;
                    break;
                case ExifInterface.ORIENTATION_ROTATE_180:
                    degree = 180;
                    break;
                case ExifInterface.ORIENTATION_ROTATE_270:
                    degree = 270;
                    break;
            }
        } catch (IOException e) {

        }

        return degree;
    }

    /**
     * 读取照片旋转角度
     *
     * @param photoUri
     * @return 角度
     */
    public static int readPictureDegree(ContentResolver resolver, Uri photoUri) {
        int degree = 0;
        Cursor cursor = resolver.query(photoUri, new String[]{MediaStore.Images.ImageColumns.ORIENTATION}, null, null, null);
        if (cursor != null) {
            if (cursor.getCount() != 1) {
                return 0;
            }
            cursor.moveToFirst();
            degree = cursor.getInt(0);
            cursor.close();
        }
        return degree;
    }

    /**
     * 旋转照片
     *
     * @param degree
     * @param bitmap
     * @return
     */
    public static Bitmap rotatingBitmap(int degree, Bitmap bitmap) {
        Bitmap reBitmap = null;
        Matrix matrix = new Matrix();
        //根据旋转角度生成旋转矩阵
        matrix.postRotate(degree);

        try {
            reBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        } catch (OutOfMemoryError e) {
            Log.e("PhotoUtil", "旋转图片：", e);
        }
        if (reBitmap == null) {
            reBitmap = bitmap;
        }
        if (reBitmap != bitmap) {
            bitmap.recycle();
        }

        return reBitmap;
    }

    /**
     * 图片裁剪为正方形
     *
     * @param bitmap
     * @return
     */
    public static Bitmap cropBitmap(Bitmap bitmap) {
        int w = bitmap.getWidth();
        int h = bitmap.getHeight();
        int cropWidth = w >= h ? h : w;

        return Bitmap.createBitmap(bitmap, (bitmap.getWidth() - cropWidth) / 2,
                (bitmap.getHeight() - cropWidth) / 2, cropWidth, cropWidth);
    }

    /**
     * 图片裁剪成圆形
     *
     * @param bitmap
     * @return
     */
    public static Bitmap getCircleBitmap(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        bitmap = cropBitmap(bitmap);//裁剪成正方形
        try {
            Bitmap circleBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(circleBitmap);
            final Paint paint = new Paint();
            final Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
            final RectF rectF = new RectF(new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()));
            float roundPx = 0.0f;
            roundPx = bitmap.getWidth();
            paint.setAntiAlias(true);
            canvas.drawARGB(0, 0, 0, 0);
            paint.setColor(Color.WHITE);
            canvas.drawRoundRect(rectF, roundPx, roundPx, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            final Rect src = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
            canvas.drawBitmap(bitmap, src, rect, paint);
            return circleBitmap;
        } catch (Exception e) {
            return bitmap;
        }
    }

    public static void saveBitmap(Bitmap bm, File file) throws IOException {
        FileOutputStream output = new FileOutputStream(file);
        bm.compress(Bitmap.CompressFormat.JPEG, 100, output);
        output.close();
    }

    public static void saveToPhotoAlbum(Context context, CharSequence title, String artist, File srcFile) throws IOException {
        String filename = srcFile.getName();
        String srcPath = srcFile.getAbsolutePath();
        File newFile = new File(new File(srcPath.substring(0, srcPath.lastIndexOf("/"))),
                filename.substring(0, filename.lastIndexOf(".")) + System.currentTimeMillis() + filename.substring(filename.lastIndexOf(".")));
        srcFile.renameTo(newFile);
        String mimeType;
        if (srcPath.endsWith(".jpeg") || srcPath.endsWith(".jpg")) {
            mimeType = "image/jpeg";
        } else if (srcPath.endsWith(".png") || srcPath.endsWith(".webp")) {
            // This should never happen.
            mimeType = "image/png";
        } else if (srcPath.endsWith(".gif")) {
            mimeType = "image/gif";
        } else {
            mimeType = "image/bmp";
        }
        final long fileSize = srcFile.length();
        ContentValues values = new ContentValues();
        values.put(MediaStore.Images.Media.DISPLAY_NAME, newFile.getName());
        values.put(MediaStore.Images.Media.TITLE, title.toString());
        values.put(MediaStore.Images.Media.SIZE, fileSize);
        values.put(MediaStore.Images.Media.MIME_TYPE, mimeType);

        values.put(MediaStore.Images.Media.ARTIST, artist);
        values.put(MediaStore.Images.Media.ORIENTATION, readPictureDegree(srcPath));
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            values.put(MediaStore.Images.Media.DATE_TAKEN, String.valueOf(System.currentTimeMillis()));
            values.put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES);
        }
        // Insert it into the database
        Uri external;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            external = MediaStore.Images.Media.getContentUri(MediaStore.VOLUME_EXTERNAL);
        } else {
            external = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        }
        Uri[] insertUri = {null};
        InputStream ist = null;
        OutputStream ost = null;
        try {
            ContentResolver resolver = context.getContentResolver();
            insertUri[0] = resolver.insert(external, values);//部分手机在这里NullPointerException
            ist = new FileInputStream(newFile);
            if (insertUri[0] != null) {
                ost = resolver.openOutputStream(insertUri[0]);
            }
            if (ost != null) {
                byte[] buffer = new byte[102400];
                int byteCount = 0;
                while ((byteCount = ist.read(buffer)) != -1) {
                    ost.write(buffer, 0, byteCount);
                }
            }
            ist.close();
            if (ost != null) {
                ost.close();
            }
        } catch (NullPointerException n) {
            throw new IOException(n.getMessage());
        }
    }


}

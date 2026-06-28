package com.example.hitboxer.util;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.hitboxer.BoxApp;

/**
 * @Title:
 * @Package: com.ldartj.base
 * @Description:
 * @author: 创客软件工作室
 * @date: 2022/1/15 14:56
 * @version: V1.0
 */
public final class PreferenceUtil {

    private static SharedPreferences sp;

    static {
        sp = BoxApp.thisApp.getSharedPreferences("store", Context.MODE_PRIVATE);
    }

    public static String getString(String key, String defValue) {
        return sp.getString(key, defValue);
    }

    public static String getString(String key) {
        return sp.getString(key, "");
    }

    public static void saveString(String key, String value) {
        SharedPreferences.Editor editor = sp.edit();
        editor.putString(key, value);
        editor.commit();
    }

    public static int getInt(String key) {
        return sp.getInt(key, 0);
    }

    public static void saveInt(String key, int value) {
        SharedPreferences.Editor editor = sp.edit();
        editor.putInt(key, value);
        editor.commit();
    }

    public static boolean getBoolean(String key) {
        return sp.getBoolean(key, false);
    }

    public static void saveBoolean(String key, boolean value) {
        SharedPreferences.Editor editor = sp.edit();
        editor.putBoolean(key, value);
        editor.commit();
    }
}

package com.example.hitboxer.util;

import android.content.Context;

/**
 * @Title:
 * @Package: com.ldartj.inspection.util
 * @Description:
 * @author: 创客软件工作室
 * @date: 2022/1/17 16:53
 * @version: V1.0
 */
public final class ViewUtil {
    private static long clickTime;

    public static boolean isFastDoubleClick() {
        if (System.currentTimeMillis() - clickTime > 300) {
            clickTime = System.currentTimeMillis();
            return false;
        }
        clickTime = System.currentTimeMillis();
        return true;
    }

    public static int dp2px(Context context, float dpValue){
        return (int) (dpValue *  context.getResources().getDisplayMetrics().density + 0.5f);
    }

    private static long count = 1;
    private static long time;

    public static boolean isFastSevenClick() {
        if (System.currentTimeMillis() - time > 300) {
            count = 1;
        } else if (++count >= 7){
            return true;
        }
        time = System.currentTimeMillis();
        return false;
    }
}

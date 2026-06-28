package com.example.hitboxer.model;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.util.ArrayList;

/**
 * @Package: com.example.hitboxer.model
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/9
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/9
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
@Keep
@Entity
public class MaintenanceItems {
    @PrimaryKey
    @NonNull
    public String model = "";  //设备型号
    public ArrayList<Items> items = new ArrayList<>();
    @Keep
    @Entity
    public static class Items {
        @PrimaryKey (autoGenerate = true)
        public long id;
        public int type;  //1，月保养  2，季度保养  3，半年保养  4，一年保养
        public String content = "";

        public Items () {}
        @Ignore
        public Items (int type, String content) {
            this.type = type;
            this.content = content;
        }
    }
}

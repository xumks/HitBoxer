package com.example.hitboxer.model.db;

import androidx.annotation.Keep;
import androidx.room.TypeConverter;

import com.example.hitboxer.model.MaintenanceItems;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;

import java.util.ArrayList;

/**
 * @Package: com.example.hitboxer.model.db
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/9
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/9
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
@Keep
public class ItemsConverter {
    @TypeConverter
    public String itemToString(ArrayList<MaintenanceItems.Items> items) {
        return new Gson().toJson(items);
    }
    @TypeConverter
    public ArrayList<MaintenanceItems.Items> fromString (String itemJson) {
        try{
            return new Gson().fromJson(itemJson, new TypeToken<ArrayList<MaintenanceItems.Items>>(){}.getType());
        } catch (JsonSyntaxException j) {}
        return new ArrayList<>(0);
    }
}

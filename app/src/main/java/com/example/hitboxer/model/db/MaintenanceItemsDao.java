package com.example.hitboxer.model.db;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.hitboxer.model.MaintenanceItems;

import java.util.List;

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
@Dao
public interface MaintenanceItemsDao {
    @Query("SELECT * FROM MaintenanceItems WHERE model=:model")
    MaintenanceItems getMaintenance (String model);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertMaintenance (MaintenanceItems ... items);

}

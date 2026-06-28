package com.example.hitboxer.model.db;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.hitboxer.model.MaintenanceRecord;

import java.util.List;

/**
 * @Package: com.example.hitboxer.model.db
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/10
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/10
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
@Dao
public interface MaintenanceRecordDao {

    @Query("SELECT * FROM MaintenanceRecord LIMIT :count OFFSET :index")
    List<MaintenanceRecord> getMaintenanceRecords(int index, int count);

    @Query("SELECT * FROM MaintenanceRecord WHERE deviceNo=:deviceNo LIMIT :count OFFSET :index")
    List<MaintenanceRecord> getMaintenanceRecords(String deviceNo, int index, int count);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertRecords (MaintenanceRecord ... records);

    @Query("SELECT COUNT(*) FROM MaintenanceRecord WHERE (finishDate>=:startDate AND finishDate<=:endDate)")
    long countMaintenanceRecordsRange(String startDate, String endDate);

    @Query("SELECT COUNT(*) FROM MaintenanceRecord ")
    long countMaintenanceRecords();
}

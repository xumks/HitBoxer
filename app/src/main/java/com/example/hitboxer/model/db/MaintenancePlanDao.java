package com.example.hitboxer.model.db;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.hitboxer.model.MaintenancePlan;

import java.util.ArrayList;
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
public interface MaintenancePlanDao {
    @Query("SELECT * FROM MaintenancePlan WHERE (planTimeMonth > 0 AND planTimeMonth-:curTime < 2592000000)  OR (planTimeQuarter > 0 AND planTimeQuarter-:curTime < 2592000000) " +
            "OR (planTimeHalf > 0 AND planTimeHalf-:curTime < 2592000000) OR (planTimeYear > 0 AND planTimeYear-:curTime < 2592000000) LIMIT :count OFFSET :index")
    List<MaintenancePlan> getMaintenancePlans(long curTime, int index, int count);

    @Query("SELECT * FROM MaintenancePlan WHERE deviceModel=:model")
    List<MaintenancePlan> getMaintenancePlans(String model);

    @Query("SELECT 1 FROM MaintenancePlan WHERE deviceNo=:deviceNo LIMIT 1")
    int hasPlan (String deviceNo);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertPlans(MaintenancePlan plan);

    @Query("SELECT COUNT(*) FROM MaintenancePlan WHERE (planTimeMonth > 0 AND planTimeMonth-:curTime < 2592000000)  OR (planTimeQuarter > 0 AND planTimeQuarter-:curTime < 2592000000) " +
            "OR (planTimeHalf > 0 AND planTimeHalf-:curTime < 2592000000) OR (planTimeYear > 0 AND planTimeYear-:curTime < 2592000000) ")
    long countWillMaintenance(long curTime);

}

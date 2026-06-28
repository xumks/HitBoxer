package com.example.hitboxer.model.db;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.hitboxer.model.RepairStep;

import java.util.List;

/**
 * @Package: com.example.hitboxer.model.db
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/8
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/8
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
@Dao
public interface RepairStepDao {
    @Query("SELECT * FROM RepairStep WHERE deviceId=:deviceId")
    List<RepairStep> getMyRepairStep(long deviceId);

    @Query("SELECT * FROM RepairStep WHERE deviceId=:deviceId ORDER BY id DESC LIMIT 1")
    RepairStep getMyLastRepairStep(long deviceId);

    @Insert
    void insertStep(RepairStep ... steps);

    @Query("DELETE FROM RepairStep WHERE deviceId=:deviceId ")
    void deleteStep (long deviceId);
}

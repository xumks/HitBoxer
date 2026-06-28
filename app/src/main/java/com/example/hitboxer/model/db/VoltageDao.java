package com.example.hitboxer.model.db;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.hitboxer.model.Model;
import com.example.hitboxer.model.Voltage;

import java.util.List;

/**
 * @Package: com.example.hitboxer.model.db
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/6
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/6
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
@Dao
public interface VoltageDao {
    @Query("SELECT * FROM Voltage")
    List<Voltage> getVoltages();
    @Query("SELECT * FROM Voltage LIMIT :count OFFSET :index")
    List<Voltage> getVoltages(int index, int count);

    @Query("SELECT * FROM Voltage ORDER BY id DESC LIMIT 1")
    Voltage getLastVoltage();

    @Insert
    void insertVoltages(Voltage... voltages);

    @Delete
    void deleteVoltages(Voltage... voltages);
}

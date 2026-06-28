package com.example.hitboxer.model.db;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.hitboxer.model.DeviceFault;
import com.example.hitboxer.model.DeviceInfo;

import java.util.List;

/**
 * @Package: com.example.hitboxer.model.db
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/12
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/12
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
@Dao
public interface DeviceFaultDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertDeviceFault(DeviceFault... faults);

    @Query("SELECT * FROM DeviceFault WHERE faultyStatus=1 LIMIT :count OFFSET :index")
    List<DeviceFault> getFaultyDevice(int index, int count);

    @Query("SELECT * FROM DeviceFault WHERE faultyStatus=2 order by repairDate desc LIMIT :count OFFSET :index")
    List<DeviceFault> getFaultyDeviceFinished(int index, int count);

    @Query("SELECT COUNT(*) FROM DeviceFault WHERE faultyStatus=2 AND (finishDate>=:startDate AND finishDate<=:endDate)")
    long countFinishedRange(String startDate, String endDate);

    @Query("SELECT * FROM DeviceFault WHERE faultyStatus=2 AND number=:deviceNo LIMIT :count OFFSET :index")
    List<DeviceFault> getFaultyDeviceFinished(String deviceNo, int index, int count);

    @Query("SELECT COUNT(*) FROM DeviceFault WHERE faultyStatus=2")
    long countFaultyDeviceFinished();

    @Query("SELECT COUNT(*) FROM DeviceFault WHERE faultyStatus=1")
    long countFaultyDevice();

    @Delete
    void deleteDeviceFault (DeviceFault... faults);
}

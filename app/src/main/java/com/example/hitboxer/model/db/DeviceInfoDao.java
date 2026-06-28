package com.example.hitboxer.model.db;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.hitboxer.model.DeviceInfo;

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
public interface DeviceInfoDao {
    @Query("SELECT * FROM DeviceInfo ORDER BY number DESC")
    List<DeviceInfo> getDeviceInfos();


    @Query("SELECT * FROM DeviceInfo LIMIT :count OFFSET :index")
    List<DeviceInfo> getDeviceInfos(int index, int count);

    @Query("SELECT * FROM DeviceInfo WHERE number LIKE '%' || :keys || '%'  OR brand LIKE '%' || :keys || '%' OR name LIKE '%' || :keys || '%' OR model LIKE '%' || :keys || '%' OR position LIKE '%' || :keys || '%' LIMIT :count OFFSET :index")
    List<DeviceInfo> getDeviceInfos(String keys, int index, int count);

    @Query("SELECT 1 FROM DeviceInfo WHERE number =:number LIMIT 1")
    int hasDeviceInfo (String number);

    @Insert (onConflict = OnConflictStrategy.REPLACE)
    void insertDeviceInfos(DeviceInfo... infos);

    @Query("SELECT COUNT(*) FROM DeviceInfo ")
    long countDevice ();

    @Query("DELETE FROM DeviceInfo WHERE number =:number;")
    int deleDeviceInfo (String number);

}

package com.example.hitboxer.model.db;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.hitboxer.model.SparesConsume;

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
public interface SparesConsumeDao {
    @Query("SELECT * FROM SparesConsume WHERE deviceId=:deviceId ")
    List<SparesConsume> getMySparesConsume(long deviceId);

    @Query("SELECT * FROM SparesConsume WHERE deviceId1=:deviceId LIMIT :count OFFSET :index")
    List<SparesConsume> getMySparesConsume(long deviceId, int index, int count);

    @Query("SELECT * FROM SparesConsume LIMIT :count OFFSET :index")
    List<SparesConsume> getSparesConsume(int index, int count);

    @Query("SELECT * FROM SparesConsume WHERE deviceId=:deviceId ORDER BY id DESC LIMIT 1")
    SparesConsume getLastConsume(long deviceId);

    @Insert
    void insertSparesConsume (SparesConsume ... consumes);
//删除维修单中的备品
    @Query("DELETE FROM SparesConsume WHERE deviceId=:deviceId ")
    void deleteSparesConsume (long deviceId);

    @Query("SELECT COUNT(*) FROM SparesConsume")
    long countConsume();

    @Query("SELECT SUM(count) FROM SparesConsume")
    long sumSpares();
}

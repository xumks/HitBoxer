package com.example.hitboxer.model.db;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.hitboxer.model.Model;
import com.example.hitboxer.model.Producer;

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
public interface ProducerDao {
    @Query("SELECT * FROM Producer")
    List<Producer> getProducers();
    @Query("SELECT * FROM Producer LIMIT :count OFFSET :index")
    List<Producer> getProducers(int index, int count);

    @Query("SELECT * FROM Producer ORDER BY id DESC LIMIT 1")
    Producer getLastProducer();

    @Insert
    void insertProducers(Producer... producers);

    @Delete
    void deleteProducers(Producer... producers);
}

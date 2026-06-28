package com.example.hitboxer.model.db;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.hitboxer.model.Brand;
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
public interface ModelDao {
    @Query("SELECT * FROM Model")
    List<Model> getModels();
    @Query("SELECT * FROM Model LIMIT :count OFFSET :index")
    List<Model> getModels(int index, int count);

    @Query("SELECT * FROM Model ORDER BY id DESC LIMIT 1")
    Model getLastModel();

    @Insert
    void insertModels(Model... models);

    @Delete
    void deleteModels (Model... models);

    @Query("SELECT COUNT(*) FROM Model")
    long countType();
}

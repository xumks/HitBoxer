package com.example.hitboxer.model.db;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.hitboxer.model.Spares;

import java.util.List;

/**
 * @Package: com.example.hitboxer.model.db
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/7
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/7
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
@Dao
public interface SparesDao {
    @Query("SELECT * FROM Spares")
    List<Spares> getSpares();
    @Query("SELECT * FROM Spares WHERE name LIKE '%' || :keys || '%' OR brand LIKE '%' || :keys || '%' OR model LIKE '%' || :keys || '%' OR deviceModel LIKE '%' || :keys || '%' OR purpose LIKE '%' || :keys || '%' LIMIT :count OFFSET :index")
    List<Spares> getSpares(String keys, int index, int count);


    @Insert
    void insertSpares(Spares... spares);

    @Delete
    void deleteSpares (Spares... spares);

    @Query("SELECT COUNT(*) FROM Spares")
    long countSpares();
}

package com.example.hitboxer.model.db;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.hitboxer.model.Type;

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
public interface TypeDao {
    @Query("SELECT * FROM Type")
    List<Type> getTypes();
    @Query("SELECT * FROM Type LIMIT :count OFFSET :index")
    List<Type> getTypes(int index, int count);

    @Query("SELECT * FROM Type ORDER BY id DESC LIMIT 1")
    Type getLastType();

    @Insert
    void insertTypes(Type... types);

    @Delete
    void deleteTypes(Type... types);

    @Query("SELECT COUNT(*) FROM Type")
    long countType();
}

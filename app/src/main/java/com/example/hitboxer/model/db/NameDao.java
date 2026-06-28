package com.example.hitboxer.model.db;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.hitboxer.model.Name;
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
public interface NameDao {
    @Query("SELECT * FROM Name")
    List<Name> getNames();
    @Query("SELECT * FROM Name LIMIT :count OFFSET :index")
    List<Name> getNames(int index, int count);

    @Query("SELECT * FROM Name ORDER BY id DESC LIMIT 1")
    Name getLastName();

    @Insert
    void insertNames(Name... names);

    @Delete
    void deleteNames (Name... names);
}

package com.example.hitboxer.model.db;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.hitboxer.model.Brand;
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
public interface BrandDao {
    @Query("SELECT * FROM Brand")
    List<Brand> getBrands();
    @Query("SELECT * FROM Brand LIMIT :count OFFSET :index")
    List<Brand> getBrands(int index, int count);

    @Query("SELECT * FROM Brand ORDER BY id DESC LIMIT 1")
    Brand getLastBrand();

    @Insert
    void insertBrands(Brand... brands);

    @Delete
    void deleteBrands (Brand... brands);
}

package com.example.hitboxer.model;

import androidx.annotation.Keep;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

/**
 * @Package: com.example.hitboxer.model
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/6
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/6
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
@Keep
@Entity
public class Producer {
    @PrimaryKey(autoGenerate = true)
    public long id;
    public String name = "";

    public Producer () {}
    @Ignore
    public Producer(String name) {
        this.name = name;
    }
}

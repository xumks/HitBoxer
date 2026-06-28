package com.example.hitboxer.model;

import androidx.annotation.Keep;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * @Package: com.example.hitboxer.model
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/8
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/8
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
@Keep
@Entity
public class RepairStep {
    @PrimaryKey (autoGenerate = true)
    public long id;
    public long deviceId;
    public String content = "";
    public String imgPath = "";
}

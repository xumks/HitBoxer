package com.example.hitboxer.model;

import androidx.annotation.Keep;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * @Package: com.example.hitboxer.model
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/7
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/7
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
@Keep
@Entity
public class Spares {
    @PrimaryKey (autoGenerate = true)
    public long id;
    public String deviceModel = ""; //设备型号
    public String name = "";
    public String brand = "";
    public String model = "";
    public String partNo = "";  //公司料号
    public String purpose = "";  //备品功能
    public String img = "";  //备品图片
}

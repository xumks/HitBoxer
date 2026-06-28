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
public class SparesConsume {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public long deviceId;// 故障单 ID

    public long deviceId1; //设备ID
    public long sparesId;  //备品 ID
    public String deviceModel = ""; //设备型号
    public String name = "";//
    public String brand = "";
    public String model = "";
    public String partNo = "";  //公司料号
    public String function = "";  //备品功能
    public String img = "";  //备品图片
    public long count; //数量

}

package com.example.hitboxer.model;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

/**
 * @Package: com.example.hitboxer.model
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/10
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/10
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
@Keep
@Entity
public class MaintenancePlan {
    @PrimaryKey
    @NonNull
    public String deviceNo = "";   //设备编号
    public String deviceModel = "";//设备型号
    public long planTimeMonth;     //月计划时间
    public long planTimeQuarter;   //季度计划时间
    public long planTimeHalf;      //半年计划时间
    public long planTimeYear;      //一年计划时间
    @Ignore
    public String type;      //
    @Ignore
    public String planTime;      //
}

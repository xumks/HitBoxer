package com.example.hitboxer.model;

import android.os.Parcel;
import android.os.Parcelable;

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
public class DeviceInfo implements Parcelable {
    @PrimaryKey(autoGenerate = true)
    public long id;
    public String number = "";   //设备编号
    public String name = "";  //设备名称
    public String brand = "";  //设备品牌
    public String model = "";   //型号
    public String factoryDate = "";//出厂日期
    public String factoryNo = "";  //出厂编号
    public String producer = "";   //产地
    public String type = "";   //类型
    public String voltage = "";  //电压
    public String position = "";  //位置
    public String status = "";  //设备状态
    public String buyDate = "";  //采购日期
    public String upkeepStatus = "";  //保养状态

    public DeviceInfo () {}
    @Ignore
    protected DeviceInfo(Parcel in) {
        id = in.readLong();
        number = in.readString();
        name = in.readString();
        brand = in.readString();
        model = in.readString();
        factoryDate = in.readString();
        factoryNo = in.readString();
        producer = in.readString();
        type = in.readString();
        voltage = in.readString();
        position = in.readString();
        status = in.readString();
        buyDate = in.readString();
        upkeepStatus = in.readString();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(id);
        dest.writeString(number);
        dest.writeString(name);
        dest.writeString(brand);
        dest.writeString(model);
        dest.writeString(factoryDate);
        dest.writeString(factoryNo);
        dest.writeString(producer);
        dest.writeString(type);
        dest.writeString(voltage);
        dest.writeString(position);
        dest.writeString(status);
        dest.writeString(buyDate);
        dest.writeString(upkeepStatus);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Ignore
    public static final Creator<DeviceInfo> CREATOR = new Creator<DeviceInfo>() {
        @Override
        public DeviceInfo createFromParcel(Parcel in) {
            return new DeviceInfo(in);
        }

        @Override
        public DeviceInfo[] newArray(int size) {
            return new DeviceInfo[size];
        }
    };
}

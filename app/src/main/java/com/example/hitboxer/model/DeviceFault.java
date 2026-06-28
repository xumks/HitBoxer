package com.example.hitboxer.model;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

/**
 * @Package: com.example.hitboxer.model
 * @Description:
 * @Author: 涣然一网软件开发工作室
 * @CreateDate: 2023/7/12
 * @UpdateUser: 更新者
 * @UpdateDate: 2023/7/12
 * @UpdateRemark: 更新说明
 * @Version: 1.0
 */
@Keep
@Entity
public class DeviceFault implements Parcelable {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public long deviceId1;//设备ID

    public String number = ""; //设备编号
    public String name = "";  //设备名称
    public String brand = "";  //设备品牌
    public String model = "";   //型号

    public String fault = "";  //故障现象
    public String repairDate = "";  //报修日期
    public String finishDate;  //完成日期
    public int faultyStatus;  //维修状态： 1待处理， 2已完成

    public DeviceFault () {}
    @Ignore
    protected DeviceFault(Parcel in) {
        id = in.readLong();
        deviceId1 = in.readLong();
        number = in.readString();
        name = in.readString();
        brand = in.readString();
        model = in.readString();
        fault = in.readString();
        repairDate = in.readString();
        finishDate = in.readString();
        faultyStatus = in.readInt();
    }
    @Ignore
    public static final Creator<DeviceFault> CREATOR = new Creator<DeviceFault>() {
        @Override
        public DeviceFault createFromParcel(Parcel in) {
            return new DeviceFault(in);
        }

        @Override
        public DeviceFault[] newArray(int size) {
            return new DeviceFault[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        parcel.writeLong(id);
        parcel.writeLong(deviceId1);
        parcel.writeString(number);
        parcel.writeString(name);
        parcel.writeString(brand);
        parcel.writeString(model);
        parcel.writeString(fault);
        parcel.writeString(repairDate);
        parcel.writeString(finishDate);
        parcel.writeInt(faultyStatus);
    }
}

package com.example.hitboxer.model.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.example.hitboxer.model.Brand;
import com.example.hitboxer.model.DeviceFault;
import com.example.hitboxer.model.DeviceInfo;
import com.example.hitboxer.model.MaintenanceItems;
import com.example.hitboxer.model.MaintenancePlan;
import com.example.hitboxer.model.MaintenanceRecord;
import com.example.hitboxer.model.Model;
import com.example.hitboxer.model.Name;
import com.example.hitboxer.model.Producer;
import com.example.hitboxer.model.RepairStep;
import com.example.hitboxer.model.Spares;
import com.example.hitboxer.model.SparesConsume;
import com.example.hitboxer.model.Type;
import com.example.hitboxer.model.Voltage;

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
@Database(entities = {Type.class, Name.class, Brand.class, Model.class, Producer.class, Voltage.class,
        DeviceInfo.class, Spares.class, SparesConsume.class, RepairStep.class, MaintenanceItems.class,
        MaintenanceRecord.class, MaintenancePlan.class, DeviceFault.class}, version = 1, exportSchema = false)
@TypeConverters ({ItemsConverter.class})
public abstract class BoxDatabase extends RoomDatabase {
    private static BoxDatabase instance;

    public static BoxDatabase getInstance(Context context) {
        if (instance == null) {
            synchronized (BoxDatabase.class) {
                return instance = Room.databaseBuilder(context, BoxDatabase.class, "box_db").build();
            }
        }
        return instance;
    }

    public static void closeDatabase() {
        synchronized (BoxDatabase.class) {
            if (instance != null && instance.isOpen()) {
                instance.close();
                instance = null;
            }
        }
    }

    public abstract TypeDao getTypeDao();//设备类型
    public abstract NameDao getNameDao();//设备名称
    public abstract BrandDao getBrandDao();//设备品牌
    public abstract ModelDao getModelDao();//设备型号
    public abstract ProducerDao getProducerDao();
    public abstract VoltageDao getVoltageDao();
    public abstract DeviceInfoDao getDeviceInfoDao();
    public abstract SparesDao getSparesDao();
    public abstract SparesConsumeDao getSparesConsumeDao();
    public abstract RepairStepDao getRepairStepDao();
    public abstract MaintenanceItemsDao getMaintenanceItemsDao();
    public abstract MaintenanceRecordDao getMaintenanceRecordDao();
    public abstract MaintenancePlanDao getMaintenancePlanDao();
    public abstract DeviceFaultDao getDeviceFaultDao();

}

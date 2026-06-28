package com.example.hitboxer.model;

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
public class AdapterData {
    public int type;
    public Object data;
    public String title;
    public boolean opened;

    public AdapterData(int type, Object data) {
        this.type = type;
        this.data = data;
    }

    public AdapterData(int type, String title, Object data, boolean opened) {
        this.type = type;
        this.title = title;
        this.data = data;
        this.opened = opened;
    }
}

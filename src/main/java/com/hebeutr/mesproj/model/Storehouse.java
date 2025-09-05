package com.hebeutr.mesproj.model;

import java.util.List;

public class Storehouse {
    private int storehouse_id;//仓库id
    private String storehouse_name;//仓库名称
    private String storehouse_address;//仓库地址


    private int storehouse_capacity;//仓库容量、存储单元多少

    private String storehouse_type;//仓库类型 String

    private String storehouse_desc;//仓库描述

    private int storehouse_status;//仓库状态（正常1、维护2、弃用3、问题4）

    private int storehouse_groupid;//仓库管理组ID，去掉

    @Override
    public String toString() {
        return "Storehouse{" +
                "storehouse_id=" + storehouse_id +
                ", storehouse_name='" + storehouse_name + '\'' +
                ", storehouse_address='" + storehouse_address + '\'' +
                ", storehouse_capacity=" + storehouse_capacity +
                ", storehouse_type=" + storehouse_type +
                ", storehouse_desc='" + storehouse_desc + '\'' +
                ", storehouse_status='" + storehouse_status + '\'' +
                ", storehouse_groupid=" + storehouse_groupid +
                '}';
    }

    public int getStorehouse_id() {
        return storehouse_id;
    }

    public void setStorehouse_id(int storehouse_id) {
        this.storehouse_id = storehouse_id;
    }

    public String getStorehouse_name() {
        return storehouse_name;
    }

    public void setStorehouse_name(String storehouse_name) {
        this.storehouse_name = storehouse_name;
    }

    public String getStorehouse_address() {
        return storehouse_address;
    }

    public void setStorehouse_address(String storehouse_address) {
        this.storehouse_address = storehouse_address;
    }

    public int getStorehouse_capacity() {
        return storehouse_capacity;
    }

    public void setStorehouse_capacity(int storehouse_capacity) {
        this.storehouse_capacity = storehouse_capacity;
    }

    public String getStorehouse_type() {
        return storehouse_type;
    }

    public void setStorehouse_type(String storehouse_type) {
        this.storehouse_type = storehouse_type;
    }

    public String getStorehouse_desc() {
        return storehouse_desc;
    }

    public void setStorehouse_desc(String storehouse_desc) {
        this.storehouse_desc = storehouse_desc;
    }

    public int getStorehouse_status() {
        return storehouse_status;
    }

    public void setStorehouse_status(int storehouse_status) {
        this.storehouse_status = storehouse_status;
    }

    public int getStorehouse_groupid() {
        return storehouse_groupid;
    }

    public void setStorehouse_groupid(int storehouse_groupid) {
        this.storehouse_groupid = storehouse_groupid;
    }
}

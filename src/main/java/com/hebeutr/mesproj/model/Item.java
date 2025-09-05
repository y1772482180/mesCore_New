package com.hebeutr.mesproj.model;

import java.util.List;

public class Item {
    private int     item_id;//ID
    private String item_name;//名称

    private int item_type;//种类(设备1，其他)
    //单位
    private String  item_unit;//单位
    private float    item_num;//数量
    private float    item_price;//单价

    private String item_priceunit;//价格单位

    private float   item_storeresource;//物品存储消耗的存储单元，怎么定义
    private String item_desc;//描述

    private int     item_storehouseid;//仓库ID



    //关联equipment

    //可不可以材料ID做外码，单设一个材料类


    @Override
    public String toString() {
        return "Item{" +
                "  item_id=" + item_id +
                ", item_name='" + item_name + '\'' +
                ", item_type='" + item_type + '\'' +
                ", item_unit='" + item_unit + '\'' +
                ", item_num=" + item_num +
                ", item_price=" + item_price +
                ", item_priceunit='" + item_priceunit + '\'' +
                ", item_storeresource=" + item_storeresource +
                ", item_desc='" + item_desc + '\'' +
                ", item_storehouseid=" + item_storehouseid +'\'' +
                '}';
    }

    public int getItem_id() {
        return item_id;
    }

    public void setItem_id(int item_id) {
        this.item_id = item_id;
    }

    public String getItem_name() {
        return item_name;
    }

    public void setItem_name(String item_name) {
        this.item_name = item_name;
    }

    public int getItem_type() {
        return item_type;
    }

    public void setItem_type(int item_type) {
        this.item_type = item_type;
    }

    public String getItem_unit() {
        return item_unit;
    }

    public void setItem_unit(String item_unit) {
        this.item_unit = item_unit;
    }

    public float getItem_num() {
        return item_num;
    }

    public void setItem_num(float item_num) {
        this.item_num = item_num;
    }

    public float getItem_price() {
        return item_price;
    }

    public void setItem_price(float item_price) {
        this.item_price = item_price;
    }

    public String getItem_priceunit() {
        return item_priceunit;
    }

    public void setItem_priceunit(String item_priceunit) {
        this.item_priceunit = item_priceunit;
    }

    public float getItem_storeresource() {
        return item_storeresource;
    }

    public void setItem_storeresource(float item_storeresource) {
        this.item_storeresource = item_storeresource;
    }

    public String getItem_desc() {
        return item_desc;
    }

    public void setItem_desc(String item_desc) {
        this.item_desc = item_desc;
    }

    public int getItem_storehouseid() {
        return item_storehouseid;
    }

    public void setItem_storehouseid(int item_storehouseid) {
        this.item_storehouseid = item_storehouseid;
    }
}

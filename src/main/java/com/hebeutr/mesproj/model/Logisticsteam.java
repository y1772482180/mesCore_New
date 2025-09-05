package com.hebeutr.mesproj.model;

public class Logisticsteam {//物流组
    private int logisticsteam_id;  //物流团队id
    private String logisticsteam_name;//名称

    private int logisticsteam_type;//类型(核心1、采购2、运输3、仓库4)
    private String logisticsteam_desc;//描述

    @Override
    public String toString() {
        return "Logisticsteam{" +
                "logisticsteam_id=" + logisticsteam_id +
                ", logisticsteam_name='" + logisticsteam_name + '\'' +
                ", logisticsteam_type='" + logisticsteam_type + '\'' +
                ", logisticsteam_desc='" + logisticsteam_desc + '\'' +
                '}';
    }

    public int getLogisticsteam_id() {
        return logisticsteam_id;
    }

    public void setLogisticsteam_id(int logisticsteam_id) {
        this.logisticsteam_id = logisticsteam_id;
    }

    public String getLogisticsteam_name() {
        return logisticsteam_name;
    }

    public void setLogisticsteam_name(String logisticsteam_name) {
        this.logisticsteam_name = logisticsteam_name;
    }

    public int getLogisticsteam_type() {
        return logisticsteam_type;
    }

    public void setLogisticsteam_type(int logisticsteam_type) {
        this.logisticsteam_type = logisticsteam_type;
    }

    public String getLogisticsteam_desc() {
        return logisticsteam_desc;
    }

    public void setLogisticsteam_desc(String logisticsteam_desc) {
        this.logisticsteam_desc = logisticsteam_desc;
    }
}

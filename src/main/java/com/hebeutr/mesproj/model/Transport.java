package com.hebeutr.mesproj.model;

import java.util.Date;

public class Transport {


    private int id;//唯一标识

    private int fromId;//出发地id
    private int toId;//目的地id
    private int fromType;//出发地类型(仓库1，工艺组2，供应商3)
    private int toType;//目的地类型(仓库1，工艺组2，经销商3)

    private int status;//状态(请求1，未开始2，待发出3，待接收4，已完成5)
    private Date createTime;//创建时间
    private int createrId;//创建人id

    private String fromLocation;//出发地
    private String toLocation;//目的地

    private String description; // 物品描述
    private int managerId;//运输负责组id

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getFromId() {
        return fromId;
    }

    public void setFromId(int fromId) {
        this.fromId = fromId;
    }

    public int getToId() {
        return toId;
    }

    public void setToId(int toId) {
        this.toId = toId;
    }

    public int getFromType() {
        return fromType;
    }

    public void setFromType(int fromType) {
        this.fromType = fromType;
    }

    public int getToType() {
        return toType;
    }

    public void setToType(int toType) {
        this.toType = toType;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public int getCreaterId() {
        return createrId;
    }

    public void setCreaterId(int createrId) {
        this.createrId = createrId;
    }

    public String getFromLocation() {
        return fromLocation;
    }

    public void setFromLocation(String fromLocation) {
        this.fromLocation = fromLocation;
    }

    public String getToLocation() {
        return toLocation;
    }

    public void setToLocation(String toLocation) {
        this.toLocation = toLocation;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getManagerId() {
        return managerId;
    }

    public void setManagerId(int managerId) {
        this.managerId = managerId;
    }

    @Override
    public String toString() {
        return "TransportRequest{" +
                "id='" + id + '\'' +
                ", fromId=" + fromId +
                ", toId=" + toId +
                ", fromType=" + fromType +
                ", toType=" + toType +
                ", status=" + status +
                ", createTime=" + createTime +
                ", createrId=" + createrId +
                ", fromLocation='" + fromLocation + '\'' +
                ", toLocation='" + toLocation + '\'' +
                ", description='" + description + '\'' +
                ", managerId=" + managerId +
                '}';
    }
}

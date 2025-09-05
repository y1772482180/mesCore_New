package com.hebeutr.mesproj.model;

import java.util.Date;

public class Maintenance {
    private int id;// 维修单号
    private int equipment_id;// 设备编号
    private int status;// 维修状态
    private String description;// 维修描述
    private Date start_time;// 维修开始时间
    private Date end_time;// 维修结束时间
    private int worker_id;// 维修人员编号
    private int processGroup_id;// 要维修的设备所属工艺组的编号

    @Override
    public String toString() {
        return "Maintenance{" +
                "id=" + id +
                ", equipment_id=" + equipment_id +
                ", status=" + status +
                ", description='" + description + '\'' +
                ", start_time=" + start_time +
                ", end_time=" + end_time +
                ", worker_id=" + worker_id +
                ", processGroup_id=" + processGroup_id +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getEquipment_id() {
        return equipment_id;
    }

    public void setEquipment_id(int equipment_id) {
        this.equipment_id = equipment_id;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getStart_time() {
        return start_time;
    }

    public void setStart_time(Date start_time) {
        this.start_time = start_time;
    }

    public Date getEnd_time() {
        return end_time;
    }

    public void setEnd_time(Date end_time) {
        this.end_time = end_time;
    }

    public int getWorker_id() {
        return worker_id;
    }

    public void setWorker_id(int worker_id) {
        this.worker_id = worker_id;
    }

    public int getProcessGroup_id() {
        return processGroup_id;
    }

    public void setProcessGroup_id(int processGroup_id) {
        this.processGroup_id = processGroup_id;
    }
}

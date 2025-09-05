package com.hebeutr.mesproj.model;

import java.util.List;

public class ProcessGroup {
    private int process_group_id;//工艺组id
    private String process_group_name;//工艺组名称
    private String process_group_description;//工艺组描述
    private int up_process_group_id;//上级工艺组id
    private int status;//工艺组状态

    private List<Task> tasks;//工艺组要完成的任务
    private List<Equipment> equipments;//工艺组管理的设备

    //private List<Proline> proliness;//工艺组管理的生产线

    @Override
    public String toString() {
        return "ProcessGroup{" +
                "process_group_id=" + process_group_id +
                ", process_group_name='" + process_group_name + '\'' +
                ", process_group_description='" + process_group_description + '\'' +
                ", up_process_group_id=" + up_process_group_id +
                ", status=" + status +
                ", tasks=" + tasks +
                ", equipments=" + equipments +
                //", proliness=" + proliness +
                '}';
    }

    public int getProcess_group_id() {
        return process_group_id;
    }

    public void setProcess_group_id(int process_group_id) {
        this.process_group_id = process_group_id;
    }

    public String getProcess_group_name() {
        return process_group_name;
    }

    public void setProcess_group_name(String process_group_name) {
        this.process_group_name = process_group_name;
    }

    public String getProcess_group_description() {
        return process_group_description;
    }

    public void setProcess_group_description(String process_group_description) {
        this.process_group_description = process_group_description;
    }

    public int getUp_process_group_id() {
        return up_process_group_id;
    }

    public void setUp_process_group_id(int up_process_group_id) {
        this.up_process_group_id = up_process_group_id;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }

    public List<Equipment> getEquipments() {
        return equipments;
    }

    public void setEquipments(List<Equipment> equipments) {
        this.equipments = equipments;
    }

   // public List<Proline> getProliness() {
   //     return proliness;
   // }

   // public void setProliness(List<Proline> proliness) {
    //    this.proliness = proliness;
   // }
}

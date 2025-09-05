package com.hebeutr.mesproj.model;

import java.util.Date;
import java.util.List;

public class Task {
    private int task_id;
    private String task_name;
    private String task_description;
    private int task_priority;
    private int task_status;
    private Date task_start_date;
    private Date task_end_date;
    private int assignee_id;//负责人id
    private int process_group_id;
    private List<Integer> taskDependency;
    private double budget;
    private int file_id; // 文件id
    private int projectGroup;

    public int getTask_id() {
        return task_id;
    }

    public void setTask_id(int task_id) {
        this.task_id = task_id;
    }

    public String getTask_name() {
        return task_name;
    }

    public void setTask_name(String task_name) {
        this.task_name = task_name;
    }

    public String getTask_description() {
        return task_description;
    }

    public void setTask_description(String task_description) {
        this.task_description = task_description;
    }

    public int getTask_priority() {
        return task_priority;
    }

    public void setTask_priority(int task_priority) {
        this.task_priority = task_priority;
    }

    public int getTask_status() {
        return task_status;
    }

    public void setTask_status(int task_status) {
        this.task_status = task_status;
    }

    public Date getTask_start_date() {
        return task_start_date;
    }

    public void setTask_start_date(Date task_start_date) {
        this.task_start_date = task_start_date;
    }

    public Date getTask_end_date() {
        return task_end_date;
    }

    public void setTask_end_date(Date task_end_date) {
        this.task_end_date = task_end_date;
    }

    public int getAssignee_id() {
        return assignee_id;
    }

    public void setAssignee_id(int assignee_id) {
        this.assignee_id = assignee_id;
    }

    public int getProcess_group_id() {
        return process_group_id;
    }

    public void setProcess_group_id(int process_group_id) {
        this.process_group_id = process_group_id;
    }

    public List<Integer> getTaskDependency() {
        return taskDependency;
    }

    public void setTaskDependency(List<Integer> taskDependency) {
        this.taskDependency = taskDependency;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public int getFile_id() {
        return file_id;
    }

    public void setFile_id(int file_id) {
        this.file_id = file_id;
    }

    public int getProjectGroup() {
        return projectGroup;
    }

    public void setProjectGroup(int projectGroup) {
        this.projectGroup = projectGroup;
    }

    @Override
    public String toString() {
        return "Task{" +
                "task_id=" + task_id +
                ", task_name='" + task_name + '\'' +
                ", task_description='" + task_description + '\'' +
                ", task_priority=" + task_priority +
                ", task_status=" + task_status +
                ", task_start_date=" + task_start_date +
                ", task_end_date=" + task_end_date +
                ", assignee_id=" + assignee_id +
                ", process_group_id=" + process_group_id +
                ", taskDependency=" + taskDependency +
                ", budget=" + budget +
                ", file_id=" + file_id +
                ", projectGroup=" + projectGroup +
                '}';
    }
}

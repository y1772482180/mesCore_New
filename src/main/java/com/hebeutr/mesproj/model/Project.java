package com.hebeutr.mesproj.model;

import java.util.List;

public class Project {


    public int getProject_id() {
        return project_id;
    }

    public void setProject_id(int project_id) {
        this.project_id = project_id;
    }

    public String getProject_name() {
        return project_name;
    }

    public void setProject_name(String project_name) {
        this.project_name = project_name;
    }

    public String getProject_description() {
        return project_description;
    }

    public void setProject_description(String project_description) {
        this.project_description = project_description;
    }

    public int getProject_manager() {
        return project_manager;
    }

    public void setProject_manager(int project_manager) {
        this.project_manager = project_manager;
    }

    public String getProject_status() {
        return project_status;
    }

    public void setProject_status(String project_status) {
        this.project_status = project_status;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getProject_file() {
        return project_file;
    }

    public void setProject_file(String project_file) {
        this.project_file = project_file;
    }

    public int getProject_from_id() {
        return project_from_id;
    }

    public void setProject_from_id(int project_from_id) {
        this.project_from_id = project_from_id;
    }

    public int getProject_to_id() {
        return project_to_id;
    }

    public void setProject_to_id(int project_to_id) {
        this.project_to_id = project_to_id;
    }

    public String getBegin_date() {
        return begin_date;
    }

    public void setBegin_date(String begin_date) {
        this.begin_date = begin_date;
    }

    public String getEnd_date() {
        return end_date;
    }

    public void setEnd_date(String end_date) {
        this.end_date = end_date;
    }

    public int getMain_project_group_id() {
        return main_project_group_id;
    }

    public void setMain_project_group_id(int main_project_group_id) {
        this.main_project_group_id = main_project_group_id;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }

    private int project_id;
    private String project_name;
    private String project_description;
    private int project_manager;
    private String project_status;
    private double budget;
    private String project_file;

    // 拉取项目的人的id
    private int project_from_id;

    // 项目对接人id
    private int project_to_id;
    private String begin_date;
    private String end_date;

    // 主项目组id
    private int main_project_group_id;

    private List<Task> tasks;

    @Override
    public String toString() {
        return "Project{" +
                "project_id=" + project_id +
                ", project_name='" + project_name + '\'' +
                ", project_description='" + project_description + '\'' +
                ", project_manager=" + project_manager +
                ", project_status='" + project_status + '\'' +
                ", budget=" + budget +
                ", project_file='" + project_file + '\'' +
                ", project_from_id=" + project_from_id +
                ", project_to_id=" + project_to_id +
                ", begin_date='" + begin_date + '\'' +
                ", end_date='" + end_date + '\'' +
                ", main_project_group_id=" + main_project_group_id +
                ", tasks=" + tasks +
                '}';
    }
}

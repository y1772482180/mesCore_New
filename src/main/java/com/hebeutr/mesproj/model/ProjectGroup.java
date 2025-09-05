package com.hebeutr.mesproj.model;

public class ProjectGroup {
    public int getProject_group_id() {
        return project_group_id;
    }

    public void setProject_group_id(int project_group_id) {
        this.project_group_id = project_group_id;
    }

    public String getProject_group_name() {
        return project_group_name;
    }

    public void setProject_group_name(String project_group_name) {
        this.project_group_name = project_group_name;
    }

    public String getProject_group_description() {
        return project_group_description;
    }

    public void setProject_group_description(String project_group_description) {
        this.project_group_description = project_group_description;
    }

    public int getUp_project_group_id() {
        return up_project_group_id;
    }

    public void setUp_project_group_id(int up_project_group_id) {
        this.up_project_group_id = up_project_group_id;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getProject_id() {
        return project_id;
    }

    public void setProject_id(int project_id) {
        this.project_id = project_id;
    }

    private int project_group_id;
    private String project_group_name;
    private String project_group_description;
    private int up_project_group_id;
    private int status;
    private int project_id;// 绑定的项目id

    @Override
    public String toString() {
        return "ProjectGroup{" +
                "project_group_id=" + project_group_id +
                ", project_group_name='" + project_group_name + '\'' +
                ", project_group_description='" + project_group_description + '\'' +
                ", up_project_group_id=" + up_project_group_id +
                ", status=" + status +
                ", project_id=" + project_id +
                '}';
    }
}

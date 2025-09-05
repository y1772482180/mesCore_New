package com.hebeutr.mesproj.model;

import java.util.List;

public class Employee {


    private int employee_id; // 员工的唯一标识符
    private String name; // 员工的姓名
    private List<Member> members; // 员工参与的公司内各种组织权限的列表
    private String skill_level; // 员工的技能等级
    private String work_status; // 员工的当前工作状态
    private Float work_hours; // 员工每月或每周的工作时长
    private Float performance_score; // 员工的绩效评分
    private String supervisor_id; // 员工的直接上级主管的员工ID
    private float base_salary; // 基本工资
    private String bank_account_number; // 银行卡号
    private String password;

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getBank_account_number() {
        return bank_account_number;
    }

    public void setBank_account_number(String bank_account_number) {
        this.bank_account_number = bank_account_number;
    }

    public float getBase_salary() {
        return base_salary;
    }

    public void setBase_salary(float base_salary) {
        this.base_salary = base_salary;
    }

    public String getSupervisor_id() {
        return supervisor_id;
    }

    public void setSupervisor_id(String supervisor_id) {
        this.supervisor_id = supervisor_id;
    }

    public Float getPerformance_score() {
        return performance_score;
    }

    public void setPerformance_score(Float performance_score) {
        this.performance_score = performance_score;
    }

    public Float getWork_hours() {
        return work_hours;
    }

    public void setWork_hours(Float work_hours) {
        this.work_hours = work_hours;
    }

    public String getWork_status() {
        return work_status;
    }

    public void setWork_status(String work_status) {
        this.work_status = work_status;
    }

    public String getSkill_level() {
        return skill_level;
    }

    public void setSkill_level(String skill_level) {
        this.skill_level = skill_level;
    }

    public List<Member> getMembers() {
        return members;
    }

    public void setMembers(List<Member> members) {
        this.members = members;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getEmployee_id() {
        return employee_id;
    }

    public void setEmployee_id(int employee_id) {
        this.employee_id = employee_id;
    }


    @Override
    public String toString() {
        return "Employee{" +
                "employee_id='" + employee_id + '\'' +
                ", name='" + name + '\'' +
                ", members=" + members +
                ", skill_level='" + skill_level + '\'' +
                ", work_status='" + work_status + '\'' +
                ", work_hours=" + work_hours +
                ", performance_score=" + performance_score +
                ", supervisor_id=" + supervisor_id +
                ", base_salary=" + base_salary +
                ", bank_account_number='" + bank_account_number + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}








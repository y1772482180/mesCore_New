package com.hebeutr.mesproj.model;

public class Member {

    private int member_id;
    private int type;
    private int ForeignID;
    private int EmployeeID;
    private String desc;
    private int character;


    public int getCharacter() {
        return character;
    }

    public void setCharacter(int character) {
        this.character = character;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public int getEmployeeID() {
        return EmployeeID;
    }

    public void setEmployeeID(int employeeID) {
        EmployeeID = employeeID;
    }

    public int getForeignID() {
        return ForeignID;
    }

    public void setForeignID(int foreignID) {
        ForeignID = foreignID;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public int getMember_id() {
        return member_id;
    }

    public void setMember_id(int member_id) {
        this.member_id = member_id;
    }

    @Override
    public String toString() {
        return "Member{" +
                "member_id=" + member_id +
                ", type=" + type +
                ", ForeignID=" + ForeignID +
                ", EmployeeID=" + EmployeeID +
                ", desc='" + desc + '\'' +
                ", character=" + character +
                '}';
    }
}

package com.hebeutr.mesproj.dto;

import com.hebeutr.mesproj.model.Member;

public class memberByEid {
    public int getMEMBER_ID() {
        return MEMBER_ID;
    }

    public void setMEMBER_ID(int MEMBER_ID) {
        this.MEMBER_ID = MEMBER_ID;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public int getForeignID() {
        return ForeignID;
    }

    public void setForeignID(int foreignID) {
        ForeignID = foreignID;
    }

    public int getEmployeeID() {
        return EmployeeID;
    }

    public void setEmployeeID(int employeeID) {
        EmployeeID = employeeID;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public int getCharacter() {
        return character;
    }

    public void setCharacter(int character) {
        this.character = character;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "memberByEid{" +
                "MEMBER_ID=" + MEMBER_ID +
                ", type=" + type +
                ", ForeignID=" + ForeignID +
                ", EmployeeID=" + EmployeeID +
                ", desc='" + desc + '\'' +
                ", character=" + character +
                ", name='" + name + '\'' +
                '}';
    }

    public void setALL(Member member){
        setMEMBER_ID(member.getMember_id());
        setType(member.getType());
        setForeignID(member.getForeignID());
        setEmployeeID(member.getEmployeeID());
        setDesc(member.getDesc());
        setCharacter(member.getCharacter());
    }

    private int MEMBER_ID;
    private int type;
    private int ForeignID;
    private int EmployeeID;
    private String desc;
    private int character;
    private String name;



}

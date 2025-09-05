package com.hebeutr.mesproj.dto;

public class memberDto2 {





    private int MEMBER_ID;
    private int type;
    private int ForeignID;
    private int EmployeeID;
    private String desc;
    private int character;
    private String name;
    private String roleName;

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

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    @Override
    public String toString() {
        return "memberDto2{" +
                "MEMBER_ID=" + MEMBER_ID +
                ", type=" + type +
                ", ForeignID=" + ForeignID +
                ", EmployeeID=" + EmployeeID +
                ", desc='" + desc + '\'' +
                ", character=" + character +
                ", name='" + name + '\'' +
                ", roleName='" + roleName + '\'' +
                '}';
    }

}

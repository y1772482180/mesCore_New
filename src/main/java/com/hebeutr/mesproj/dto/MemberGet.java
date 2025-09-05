package com.hebeutr.mesproj.dto;

import com.hebeutr.mesproj.model.Member;

public class MemberGet {


    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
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

    private int employeeId;
    private String desc;
    private int character;

    @Override
    public String toString() {
        return super.toString();
    }

    public Member toMember() {
        Member member = new Member();


        member.setEmployeeID(employeeId);
        member.setDesc(desc);
        member.setCharacter(character);
        return member;

    }
}

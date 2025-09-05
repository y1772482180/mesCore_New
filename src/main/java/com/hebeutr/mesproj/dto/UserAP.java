package com.hebeutr.mesproj.dto;

public class UserAP {
    @Override
    public String toString() {
        return "UserAP{" +
                "用户名=" + id +
                ", 密码='" + password + '\'' +
                +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


    private int id;
    private String password;



}

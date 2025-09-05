package com.hebeutr.mesproj.model;

public class PermissionUrl {
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPermission_id() {
        return permission_id;
    }

    public void setPermission_id(int permission_id) {
        this.permission_id = permission_id;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    private int id;
    private int permission_id;
    private String url;

    @Override
    public String toString() {
        return "Permission_Url{" +
                "id=" + id +
                ", permission_id=" + permission_id +
                ", url='" + url + '\'' +
                '}';
    }
}

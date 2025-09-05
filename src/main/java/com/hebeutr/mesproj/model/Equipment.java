package com.hebeutr.mesproj.model;

public class Equipment {
    private int equipment_id;//设备编号
    private String equipment_name;//设备名称
    private String equipment_category;//设备类型
    private String equipment_model;//设备型号
    private int equipment_status;//设备状态(启用1，停止2，维护3，问题4，入库5)
    private int equipment_craftteamid;//设备所属工艺团队编号

    private int equipment_userid;//当前设备使用者编号
    //private int equipment_prolineid;//当前设备所属生产线编号


    @Override
    public String toString() {
        return "Equipment{" +
                "equipment_id='" + equipment_id + '\'' +
                ", equipment_name='" + equipment_name + '\'' +
                ", equipment_category='" + equipment_category + '\'' +
                ", equipment_model='" + equipment_model + '\'' +
                ", equipment_status=" + equipment_status +
                ", equipment_craftteamid=" + equipment_craftteamid +
                ", equipment_userid=" + equipment_userid +
               // ", equipment_prolineid=" + equipment_prolineid +
                '}';
    }

    public int getEquipment_id() {
        return equipment_id;
    }

    public void setEquipment_id(int equipment_id) {
        this.equipment_id = equipment_id;
    }

    public String getEquipment_name() {
        return equipment_name;
    }

    public void setEquipment_name(String equipment_name) {
        this.equipment_name = equipment_name;
    }

    public String getEquipment_category() {
        return equipment_category;
    }

    public void setEquipment_category(String equipment_category) {
        this.equipment_category = equipment_category;
    }

    public String getEquipment_model() {
        return equipment_model;
    }

    public void setEquipment_model(String equipment_model) {
        this.equipment_model = equipment_model;
    }

    public int getEquipment_status() {
        return equipment_status;
    }

    public void setEquipment_status(int equipment_status) {
        this.equipment_status = equipment_status;
    }

    public int getEquipment_craftteamid() {
        return equipment_craftteamid;
    }

    public void setEquipment_craftteamid(int equipment_craftteamid) {
        this.equipment_craftteamid = equipment_craftteamid;
    }

    public int getEquipment_userid() {
        return equipment_userid;
    }

    public void setEquipment_userid(int equipment_userid) {
        this.equipment_userid = equipment_userid;
    }

   // public int getEquipment_prolineid() {
    //    return equipment_prolineid;
    //}

   // public void setEquipment_prolineid(int equipment_prolineid) {
   //     this.equipment_prolineid = equipment_prolineid;
    //}
}

package com.hebeutr.mesproj.model;

public class OAI {//入库出库类
    private int oai_id;//入库出库id
    private int oai_type;//入库出库类型(入库1，出库2)

    private int oai_locationid;//接受发出地点id

    private int oai_lotype;//接受发出地点类型(仓库1，工艺组2，)
    //接受发出类型
    private int oai_itemid;//入库出库物品id

    private float oai_itemnum;//入库出库物品数量
    private String oai_itemunit;//入库出库物品单位
    private String oai_status;//入库出库状态(未完成，已完成)

    private int oai_transportid;//所属运输单id

    @Override
    public String toString() {
        return "OAI{" +
                "oai_id=" + oai_id +
                ", oai_type=" + oai_type +
                ", oai_locationid=" + oai_locationid +
                ", oai_lotype=" + oai_lotype +
                ", oai_itemid='" + oai_itemid + '\'' +
                ", oai_itemnum=" + oai_itemnum +
                ", oai_itemunit='" + oai_itemunit + '\'' +
                ", oai_status='" + oai_status + '\'' +
                ", oai_transportid=" + oai_transportid +
                '}';
    }

    public int getOai_id() {
        return oai_id;
    }

    public void setOai_id(int oai_id) {
        this.oai_id = oai_id;
    }

    public int getOai_type() {
        return oai_type;
    }

    public void setOai_type(int oai_type) {
        this.oai_type = oai_type;
    }

    public int getOai_locationid() {
        return oai_locationid;
    }

    public void setOai_locationid(int oai_locationid) {
        this.oai_locationid = oai_locationid;
    }

    public int getOai_lotype() {
        return oai_lotype;
    }

    public void setOai_lotype(int oai_lotype) {
        this.oai_lotype = oai_lotype;
    }

    public int getOai_itemid() {
        return oai_itemid;
    }

    public void setOai_itemid(int oai_itemid) {
        this.oai_itemid = oai_itemid;
    }

    public float getOai_itemnum() {
        return oai_itemnum;
    }

    public void setOai_itemnum(float oai_itemnum) {
        this.oai_itemnum = oai_itemnum;
    }

    public String getOai_itemunit() {
        return oai_itemunit;
    }

    public void setOai_itemunit(String oai_itemunit) {
        this.oai_itemunit = oai_itemunit;
    }

    public String getOai_status() {
        return oai_status;
    }

    public void setOai_status(String oai_status) {
        this.oai_status = oai_status;
    }

    public int getOai_transportid() {
        return oai_transportid;
    }

    public void setOai_transportid(int oai_transportid) {
        this.oai_transportid = oai_transportid;
    }
}

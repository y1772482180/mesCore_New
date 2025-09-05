package com.hebeutr.mesproj.model;

public class Supplier {//供应商
    private int supplier_id;//供应商id
    private String supplier_name;//供应商名称
    private String supplier_address;//供应商地址
    private String supplier_phone;//供应商电话
    private String supplier_email;//供应商邮箱
    private String supplier_desc;//供应商描述


    @Override
    public String toString() {
        return "Supplier{" +
                "supplier_id=" + supplier_id +
                ", supplier_name='" + supplier_name + '\'' +
                ", supplier_address='" + supplier_address + '\'' +
                ", supplier_phone='" + supplier_phone + '\'' +
                ", supplier_email='" + supplier_email + '\'' +
                ", supplier_desc='" + supplier_desc + '\'' +
                '}';
    }

    public int getSupplier_id() {
        return supplier_id;
    }

    public void setSupplier_id(int supplier_id) {
        this.supplier_id = supplier_id;
    }

    public String getSupplier_name() {
        return supplier_name;
    }

    public void setSupplier_name(String supplier_name) {
        this.supplier_name = supplier_name;
    }

    public String getSupplier_address() {
        return supplier_address;
    }

    public void setSupplier_address(String supplier_address) {
        this.supplier_address = supplier_address;
    }

    public String getSupplier_phone() {
        return supplier_phone;
    }

    public void setSupplier_phone(String supplier_phone) {
        this.supplier_phone = supplier_phone;
    }

    public String getSupplier_email() {
        return supplier_email;
    }

    public void setSupplier_email(String supplier_email) {
        this.supplier_email = supplier_email;
    }

    public String getSupplier_desc() {
        return supplier_desc;
    }

    public void setSupplier_desc(String supplier_desc) {
        this.supplier_desc = supplier_desc;
    }
}

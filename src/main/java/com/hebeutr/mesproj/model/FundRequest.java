package com.hebeutr.mesproj.model;

import java.util.Date;

public class FundRequest {

    private int id;

    private int status;
    /*
    0 申请中
    1 已通过
    2 已发放
    3 已拒绝
     */

    // 经办人以及组别
    private int applicant; // 经办人
    private int fromType;
    private int fromId;

    // 金额
    private float amount;
    private String purpose;

    // 日期
    private Date creationDate;
    private Date approvalDate; // 接受或拒绝日期

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getApplicant() {
        return applicant;
    }

    public void setApplicant(int applicant) {
        this.applicant = applicant;
    }

    public int getFromType() {
        return fromType;
    }

    public void setFromType(int fromType) {
        this.fromType = fromType;
    }

    public int getFromId() {
        return fromId;
    }

    public void setFromId(int fromId) {
        this.fromId = fromId;
    }

    public float getAmount() {
        return amount;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public Date getApprovalDate() {
        return approvalDate;
    }

    public void setApprovalDate(Date approvalDate) {
        this.approvalDate = approvalDate;
    }

    @Override
    public String toString() {
        return "FundRequest{" +
                "id=" + id +
                ", status=" + status +
                ", applicant=" + applicant +
                ", fromType=" + fromType +
                ", fromId=" + fromId +
                ", amount=" + amount +
                ", purpose='" + purpose + '\'' +
                ", creationDate=" + creationDate +
                ", approvalDate=" + approvalDate +
                '}';
    }
}

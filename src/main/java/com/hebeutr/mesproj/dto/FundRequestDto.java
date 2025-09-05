package com.hebeutr.mesproj.dto;

public class FundRequestDto {

    // 金额
    private float amount;
    private String purpose;

    public float getAmount() {
        return amount;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    @Override
    public String toString() {
        return "FundRequestDto{" +
                "amount=" + amount +
                ", purpose='" + purpose + '\'' +
                '}';
    }
}

package com.klef.fsad.exam.Payment_Hibernate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "payment_table")

public class PaymentEntity 
{
    @Id
    private int paymentId;

    @Column(length = 100, nullable = false)
    private String paymentName;

    @Column(length = 100, nullable = false)
    private String paymentStatus;

    @Column(length = 200, nullable = false)
    private String paymentDesc;

   

    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public String getPaymentName() {
        return paymentName;
    }

    public void setPaymentName(String paymentName) {
        this.paymentName = paymentName;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getPaymentDesc() {
        return paymentDesc;
    }

    public void setPaymentDesc(String paymentDesc) {
        this.paymentDesc = paymentDesc;
    }

    @Override
    public String toString() {
        return "PaymentEntity [paymentId=" + paymentId +
                ", paymentName=" + paymentName +
                ", paymentStatus=" + paymentStatus +
                ", paymentDesc=" + paymentDesc + "]";
    }
}
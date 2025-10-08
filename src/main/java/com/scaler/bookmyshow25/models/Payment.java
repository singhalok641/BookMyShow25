package com.scaler.bookmyshow25.models;

import com.scaler.bookmyshow25.models.enums.PaymentMode;
import com.scaler.bookmyshow25.models.enums.PaymentStatus;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Payment extends BaseModel{
    private String referenceNumber;
    private PaymentMode paymentMode;
    private double amount;
    PaymentStatus paymentStatus;
}

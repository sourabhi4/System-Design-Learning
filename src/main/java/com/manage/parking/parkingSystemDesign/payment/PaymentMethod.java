package com.manage.parking.parkingSystemDesign.payment;

public interface PaymentMethod {
    PaymentTypes getPaymentType();
    void processPayment(double amount);
}

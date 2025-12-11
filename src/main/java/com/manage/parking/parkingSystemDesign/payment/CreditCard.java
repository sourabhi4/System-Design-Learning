package com.manage.parking.parkingSystemDesign.payment;

public class CreditCard implements PaymentMethod {
    @Override
    public PaymentTypes getPaymentType() {
        return PaymentTypes.CARD;
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing credit card payment of amount: $" + amount);
    }
}

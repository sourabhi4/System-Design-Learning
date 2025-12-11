package com.manage.parking.parkingSystemDesign.payment;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PaymentStrategy {
    private final Map<PaymentTypes, PaymentMethod> paymentMethods;

    public PaymentStrategy(List<PaymentMethod> paymentMethods) {
        this.paymentMethods = paymentMethods.stream()
                .collect(Collectors.toMap(
                        PaymentMethod::getPaymentType,
                        method -> method
                ));
    }

    public void payAmount(PaymentTypes paymentTypes, double amount){
        if (paymentMethods.containsKey(paymentTypes)) {
            paymentMethods.get(paymentTypes).processPayment(amount);
        } else {
            System.out.println("Payment method not supported");
        }
    }
}

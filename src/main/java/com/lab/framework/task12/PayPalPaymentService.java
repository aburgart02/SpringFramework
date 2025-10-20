package com.lab.framework.task12;

import org.springframework.stereotype.Service;

@Service
public class PayPalPaymentService implements PaymentService {

    @Override
    public void processPayment(double amount) {
        System.out.println("Оплата " + amount + " с помощью PayPal.");
    }
}
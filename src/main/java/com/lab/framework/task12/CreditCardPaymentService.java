package com.lab.framework.task12;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class CreditCardPaymentService implements PaymentService {

    @Override
    public void processPayment(double amount) {
        System.out.println("Оплата " + amount + " с помощью кредитной карты.");
    }
}
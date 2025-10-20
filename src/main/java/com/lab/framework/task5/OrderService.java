package com.lab.framework.task5;

import com.lab.framework.task12.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final PaymentService paymentService;

    @Autowired
    public OrderService(OrderRepository orderRepository, PaymentService paymentService) {
        this.orderRepository = orderRepository;
        this.paymentService = paymentService;
    }

    public void createOrder(String orderDetails) {
        String orderId = orderRepository.save(orderDetails);
        System.out.println("Successfully created " + orderId);
    }

    public void placeOrderAndPay(String orderDetails, double amount) {
        createOrder(orderDetails);
        paymentService.processPayment(amount);
    }
}
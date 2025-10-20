package com.lab.framework.task24;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Service
public class ServiceA {

    private final ServiceB serviceB;

    public ServiceA(@Lazy ServiceB serviceB) {
        this.serviceB = serviceB;
    }

    public void callB() {
        System.out.println("ServiceA вызывает ServiceB...");
        serviceB.doSomething();
    }

    public void doSomething() {
        System.out.println("ServiceA выполняет действие.");
    }
}
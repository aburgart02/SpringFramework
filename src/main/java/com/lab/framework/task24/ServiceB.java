package com.lab.framework.task24;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServiceB {

    private ServiceA serviceA;

    @Autowired
    public void setServiceA(ServiceA serviceA) {
        this.serviceA = serviceA;
    }

    public void callA() {
        System.out.println("ServiceB вызывает ServiceA...");
        serviceA.doSomething();
    }

    public void doSomething() {
        System.out.println("ServiceB выполняет действие.");
    }
}
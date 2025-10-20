package com.lab.framework.task1;

import org.springframework.stereotype.Component;

@Component
public class HelloService {

    public String sayHello() {
        return "Hello, Spring!";
    }
}
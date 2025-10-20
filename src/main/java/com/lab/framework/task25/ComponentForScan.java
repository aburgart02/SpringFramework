package com.lab.framework.task25;

import org.springframework.stereotype.Component;

@Component
public class ComponentForScan {
    public void execute() {
        System.out.println("Бин, найденный через отдельную конфигурацию @ComponentScan.");
    }
}
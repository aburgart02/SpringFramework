package com.lab.framework.task20;

import org.springframework.stereotype.Component;

@Component
public class ScannedComponent {
    public void check() {
        System.out.println("ScannedComponent был найден автоматически через @ComponentScan.");
    }
}
package com.lab.framework.task10;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class LifecycleBean {

    @PostConstruct
    public void init() {
        System.out.println("LifecycleBean (PostConstruct): Бин инициализирован.");
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("LifecycleBean (PreDestroy): Бин будет уничтожен.");
    }
}
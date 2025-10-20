package com.lab.framework.task9;

import org.springframework.stereotype.Component;
import java.time.LocalTime;

@Component
public class SingletonBean {
    private final LocalTime creationTime = LocalTime.now();

    public LocalTime getCreationTime() {
        return creationTime;
    }
}
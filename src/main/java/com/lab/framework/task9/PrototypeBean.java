package com.lab.framework.task9;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import java.time.LocalTime;

@Component
@Scope("prototype")
public class PrototypeBean {
    private final LocalTime creationTime = LocalTime.now();

    public LocalTime getCreationTime() {
        return creationTime;
    }
}
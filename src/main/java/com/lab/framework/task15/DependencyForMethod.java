package com.lab.framework.task15;

import org.springframework.stereotype.Component;

@Component
public class DependencyForMethod {
    public String getMessage() {
        return "Message from injected dependency via method";
    }
}
package com.lab.framework.task21;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class SimpleFormatter implements Formatter {
    @Override
    public String format(String input) {
        return "Simple: " + input;
    }
}
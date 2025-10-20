package com.lab.framework.task21;

import org.springframework.stereotype.Component;

@Component
public class AdvancedFormatter implements Formatter {
    @Override
    public String format(String input) {
        return "ADVANCED FORMAT -> " + input.toUpperCase();
    }
}
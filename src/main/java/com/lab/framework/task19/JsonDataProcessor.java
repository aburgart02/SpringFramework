package com.lab.framework.task19;

import org.springframework.stereotype.Component;

@Component("jsonProcessor")
public class JsonDataProcessor implements DataProcessor {
    @Override
    public String process() {
        return "Обработка JSON данных";
    }
}
package com.lab.framework.task19;

import org.springframework.stereotype.Component;

@Component("csvProcessor")
public class CsvDataProcessor implements DataProcessor {
    @Override
    public String process() {
        return "Обработка CSV данных";
    }
}
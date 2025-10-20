package com.lab.framework.task21;

import org.springframework.stereotype.Service;

@Service
public class MessageProducer {
    private final Formatter formatter;

    public MessageProducer(Formatter formatter) {
        this.formatter = formatter;
    }

    public void produce(String message) {
        System.out.println("Основной форматтер (@Primary) говорит: " + formatter.format(message));
    }
}
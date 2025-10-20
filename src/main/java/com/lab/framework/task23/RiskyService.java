package com.lab.framework.task23;

import org.springframework.stereotype.Service;

@Service
public class RiskyService {
    public void doRiskyOperation() {
        System.out.println("Выполнение рискованной операции, которая сейчас завершится с ошибкой...");
        throw new RuntimeException("Что-то пошло не так!");
    }
}
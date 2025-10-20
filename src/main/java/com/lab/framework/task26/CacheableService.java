package com.lab.framework.task26;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class CacheableService {

    @Cacheable("calculations")
    public String longCalculation(String key) {
        System.out.println("Выполняется долгое вычисление для ключа: " + key);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "Результат для " + key;
    }
}
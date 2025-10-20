package com.lab.framework.task5;

import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {
    public String save(String order) {
        System.out.println("Saving order: " + order);
        return "Order #" + System.currentTimeMillis();
    }
}
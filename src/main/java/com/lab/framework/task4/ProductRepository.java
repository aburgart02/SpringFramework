package com.lab.framework.task4;

import org.springframework.stereotype.Repository;

@Repository
public class ProductRepository {
    public String findProduct() {
        return "Laptop";
    }
}
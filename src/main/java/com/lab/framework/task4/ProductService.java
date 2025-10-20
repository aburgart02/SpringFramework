package com.lab.framework.task4;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public void printProduct() {
        System.out.println("Product found: " + productRepository.findProduct());
    }
}
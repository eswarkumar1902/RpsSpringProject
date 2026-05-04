package com.eswar.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    @GetMapping("/product")
    public String getProduct() {
        return "Product API";
    }

    @GetMapping("/product/name")
    public String getName() {
        return "Product: Laptop";
    }

    @GetMapping("/product/id")
    public String getId() {
        return "ID: 301";
    }

    @GetMapping("/product/price")
    public String getPrice() {
        return "Price: 60000";
    }

    @GetMapping("/product/brand")
    public String getBrand() {
        return "Brand: Dell";
    }
}
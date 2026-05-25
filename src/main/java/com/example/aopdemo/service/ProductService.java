package com.example.aopdemo.service;

import org.springframework.stereotype.Service;

@Service
public class ProductService {

    public void addProduct(String productName) {
        System.out.println(">> [ProductService] Đang thực thi logic thêm sản phẩm: " + productName);
    }
}

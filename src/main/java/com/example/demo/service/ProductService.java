package com.example.demo.service;

import com.example.demo.domain.Product;

import java.util.List;

public interface ProductService {
    List<Product> findAll();
    Product findById(Long id);
    void save(Product product);
    void deleteById(Long id);
    List<Product> listAll(String keyword);
    void decrementInventory(Long id);
    void incrementInventory(Long id);
}

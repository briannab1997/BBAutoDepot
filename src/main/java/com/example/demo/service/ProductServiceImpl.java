package com.example.demo.service;

import com.example.demo.domain.Product;
import com.example.demo.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Autowired
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> findAll() {
        return (List<Product>) productRepository.findAll();
    }

    @Override
    public Product findById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    @Override
    public void save(Product product) {
        productRepository.save(product);
    }

    @Override
    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    public List<Product> listAll(String keyword) {
        if (keyword != null && !keyword.isEmpty()) {
            return productRepository.findByNameContainingIgnoreCase(keyword);
        }
        return findAll();
    }

    @Override
    public void decrementInventory(Long productId) {
        Product product = findById(productId);
        if (product != null && product.getInventory() > 0) {
            product.setInventory(product.getInventory() - 1);
            save(product);
        }
    }

    @Override
    public void incrementInventory(Long productId) {
        Product product = findById(productId);
        if (product != null) {
            product.setInventory(product.getInventory() + 1);
            save(product);
        }
    }
}

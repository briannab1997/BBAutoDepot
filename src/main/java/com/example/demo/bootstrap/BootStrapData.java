package com.example.demo.bootstrap;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Product;
import com.example.demo.repositories.InhousePartRepository;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.HashSet;

@Component
public class BootStrapData implements CommandLineRunner {

    private final InhousePartRepository inhousePartRepository;
    private final OutsourcedPartRepository outsourcedPartRepository;
    private final ProductRepository productRepository;

    public BootStrapData(InhousePartRepository inhousePartRepository, OutsourcedPartRepository outsourcedPartRepository, ProductRepository productRepository) {
        this.inhousePartRepository = inhousePartRepository;
        this.outsourcedPartRepository = outsourcedPartRepository;
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {
        initialize();
    }

    private void initialize() {
        for (int i = 1; i <= 5; i++) {
            InhousePart inhousePart = new InhousePart();
            inhousePart.setName("Inhouse Part " + i);
            inhousePart.setPrice(50.0 + (i * 10));
            inhousePart.setInventory(100);
            inhousePart.setMinInventory(10);
            inhousePart.setMaxInventory(200);
            inhousePart.setManufacturer("Manufacturer " + i);
            inhousePartRepository.save(inhousePart);
        }

        for (int i = 1; i <= 5; i++) {
            OutsourcedPart outsourcedPart = new OutsourcedPart();
            outsourcedPart.setName("Outsourced Part " + i);
            outsourcedPart.setCompanyName("Outsource Co. " + i);
            outsourcedPart.setPrice(75.0 + (i * 5));
            outsourcedPart.setInventory(100);
            outsourcedPart.setMinInventory(10);
            outsourcedPart.setMaxInventory(200);
            outsourcedPartRepository.save(outsourcedPart);
        }

        Product product = new Product();
        product.setName("Product Name");
        product.setPrice(100.0);
        product.setParts(new HashSet<>());
        productRepository.save(product);
    }
}

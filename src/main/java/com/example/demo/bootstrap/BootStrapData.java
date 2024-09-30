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
        inhousePartRepository.deleteAll();
        outsourcedPartRepository.deleteAll();
        productRepository.deleteAll();

        InhousePart oilFilter = new InhousePart();
        oilFilter.setName("Oil Filter");
        oilFilter.setPrice(10.00);
        oilFilter.setMinInventory(10);
        oilFilter.setMaxInventory(200);
        oilFilter.setInventory(150);
        oilFilter.setManufacturer("Mobil");
        inhousePartRepository.save(oilFilter);

        InhousePart tires = new InhousePart();
        tires.setName("Tires");
        tires.setPrice(100.00);
        tires.setMinInventory(10);
        tires.setMaxInventory(200);
        tires.setInventory(120);
        tires.setManufacturer("Goodyear");
        inhousePartRepository.save(tires);

        OutsourcedPart headlights = new OutsourcedPart();
        headlights.setName("Headlights");
        headlights.setPrice(75.00);
        headlights.setMinInventory(5);
        headlights.setMaxInventory(150);
        headlights.setInventory(80);
        headlights.setCompanyName("Hella");
        outsourcedPartRepository.save(headlights);

        OutsourcedPart brakeRotor = new OutsourcedPart();
        brakeRotor.setName("Brake Rotor");
        brakeRotor.setPrice(50.00);
        brakeRotor.setMinInventory(10);
        brakeRotor.setMaxInventory(200);
        brakeRotor.setInventory(90);
        brakeRotor.setCompanyName("Bosch");
        outsourcedPartRepository.save(brakeRotor);

        Product coolant = new Product();
        coolant.setName("Antifreeze Coolant");
        coolant.setPrice(15.00);
        coolant.setMinInventory(5);
        coolant.setMaxInventory(150);
        coolant.setInventory(100);
        coolant.setParts(new HashSet<>());
        productRepository.save(coolant);
    }
}

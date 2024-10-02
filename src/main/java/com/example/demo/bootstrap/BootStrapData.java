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
        oilFilter.setManufacturer("Mobil 1");
        oilFilter.setCompanyName("Mobil");
        inhousePartRepository.save(oilFilter);

        InhousePart tires = new InhousePart();
        tires.setName("Tires");
        tires.setPrice(100.00);
        tires.setMinInventory(10);
        tires.setMaxInventory(200);
        tires.setInventory(120);
        tires.setManufacturer("Kumho");
        tires.setCompanyName("Kumho Tires");
        inhousePartRepository.save(tires);

        OutsourcedPart headlights = new OutsourcedPart();
        headlights.setName("Headlights");
        headlights.setPrice(75.00);
        headlights.setMinInventory(5);
        headlights.setMaxInventory(150);
        headlights.setInventory(80);
        headlights.setManufacturer("Hella");
        headlights.setCompanyName("Hella");
        outsourcedPartRepository.save(headlights);

        OutsourcedPart brakeRotor = new OutsourcedPart();
        brakeRotor.setName("Brake Rotor");
        brakeRotor.setPrice(50.00);
        brakeRotor.setMinInventory(10);
        brakeRotor.setMaxInventory(200);
        brakeRotor.setInventory(90);
        brakeRotor.setManufacturer("Bosch");
        brakeRotor.setCompanyName("Bosch");
        outsourcedPartRepository.save(brakeRotor);

        OutsourcedPart battery = new OutsourcedPart();
        battery.setName("Car Battery");
        battery.setPrice(120.00);
        battery.setMinInventory(5);
        battery.setMaxInventory(100);
        battery.setInventory(50);
        battery.setManufacturer("Exide");
        battery.setCompanyName("Exide");
        outsourcedPartRepository.save(battery);

        Product coolant = new Product();
        coolant.setName("Antifreeze Coolant");
        coolant.setPrice(15.00);
        coolant.setMinInventory(5);
        coolant.setMaxInventory(150);
        coolant.setInventory(100);
        coolant.setManufacturer("Prestone");
        coolant.setCompanyName("Prestone");
        coolant.setParts(new HashSet<>());
        productRepository.save(coolant);

        Product oil = new Product();
        oil.setName("Engine Oil");
        oil.setPrice(25.00);
        oil.setMinInventory(10);
        oil.setMaxInventory(200);
        oil.setInventory(150);
        oil.setManufacturer("Castrol");
        oil.setCompanyName("Castrol");
        oil.setParts(new HashSet<>());
        productRepository.save(oil);

        Product tireCleaner = new Product();
        tireCleaner.setName("Tire Cleaner");
        tireCleaner.setPrice(10.00);
        tireCleaner.setMinInventory(5);
        tireCleaner.setMaxInventory(100);
        tireCleaner.setInventory(70);
        tireCleaner.setManufacturer("Brand");
        tireCleaner.setCompanyName("Brand");
        tireCleaner.setParts(new HashSet<>());
        productRepository.save(tireCleaner);

        Product carWashKit = new Product();
        carWashKit.setName("Car Wash Kit");
        carWashKit.setPrice(30.00);
        carWashKit.setMinInventory(5);
        carWashKit.setMaxInventory(100);
        carWashKit.setInventory(40);
        carWashKit.setManufacturer("Brand");
        carWashKit.setCompanyName("Brand");
        carWashKit.setParts(new HashSet<>());
        productRepository.save(carWashKit);

        Product wax = new Product();
        wax.setName("Car Wax");
        wax.setPrice(20.00);
        wax.setMinInventory(5);
        wax.setMaxInventory(100);
        wax.setInventory(60);
        wax.setManufacturer("Brand");
        wax.setCompanyName("Brand");
        wax.setParts(new HashSet<>());
        productRepository.save(wax);
    }
}

package com.example.demo.service;

import org.springframework.stereotype.Service;
import javax.annotation.PostConstruct;
import java.util.HashSet;
import java.util.Set;

@Service
public class InventoryService {
    private final Set<Part> parts = new HashSet<>();

    @PostConstruct
    private void initInventory() {
        parts.add(new Part("Brake Rotor", 29.99, 125, 10, 200));
        parts.add(new Part("Oil Filter", 15.99, 200, 20, 300));
        parts.add(new Part("Headlights", 59.99, 75, 5, 150));
        parts.add(new Part("Air Filter", 19.99, 150, 10, 250));
        parts.add(new Part("Tires", 75.99, 120, 5, 180));
    }

    public boolean buyPart(String partName) {
        for (Part part : parts) {
            if (part.name.equals(partName) && part.inventory > part.minInventory) {
                part.inventory--;
                return true;
            }
        }
        return false;
    }

    public static class Part {
        final String name;
        final double price;
        int inventory;
        final int minInventory;
        final int maxInventory;

        public Part(String name, double price, int inventory, int minInventory, int maxInventory) {
            this.name = name;
            this.price = price;
            this.inventory = inventory;
            this.minInventory = minInventory;
            this.maxInventory = maxInventory;
        }

        // Add this method
        public void validateInventory() {
            if (this.inventory < this.minInventory) {
                throw new IllegalArgumentException("Inventory is lower than the minimum limit.");
            }
            if (this.inventory > this.maxInventory) {
                throw new IllegalArgumentException("Inventory exceeds the maximum limit.");
            }
        }

        public String getName() {
            return name;
        }
    }
}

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
        parts.add(new Part("Brake Rotor", 29.99, 130, 10, 200));
        parts.add(new Part("Oil Filter", 15.99, 200, 20, 300));
        parts.add(new Part("Headlights", 59.99, 75, 10, 200));
        parts.add(new Part("Air Filter", 19.99, 150, 10, 250));
        parts.add(new Part("Tires", 75.99, 120, 10, 200));
    }

    public boolean buyPart(String partName) {
        for (Part part : parts) {
            if (part.getName().equals(partName) && part.getInventory() > part.getMinInventory()) {
                part.decrementInventory();
                validateInventory(part);
                return true;
            }
        }
        return false;
    }

    private void validateInventory(Part part) {
        if (part.getInventory() < part.getMinInventory()) {
            throw new IllegalArgumentException("Inventory is lower than the minimum limit.");
        }
        if (part.getInventory() > part.getMaxInventory()) {
            throw new IllegalArgumentException("Inventory exceeds the maximum limit.");
        }
    }

    public static class Part {
        private final String name;
        private final double price;
        private int inventory;
        private final int minInventory;
        private final int maxInventory;

        public Part(String name, double price, int inventory, int minInventory, int maxInventory) {
            this.name = name;
            this.price = price;
            this.inventory = inventory;
            this.minInventory = minInventory;
            this.maxInventory = maxInventory;
        }

        public String getName() {
            return name;
        }

        public int getInventory() {
            return inventory;
        }

        public int getMinInventory() {
            return minInventory;
        }

        public int getMaxInventory() {
            return maxInventory;
        }

        public void decrementInventory() {
            this.inventory--;
        }
    }
}

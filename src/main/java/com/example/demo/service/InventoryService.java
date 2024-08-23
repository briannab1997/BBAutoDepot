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
        parts.add(new Part("Brake Rotor", 29.99, 125));
        parts.add(new Part("Oil Filter", 15.99, 200));
        parts.add(new Part("Headlights", 59.99, 75));
        parts.add(new Part("Air Filter", 19.99, 150));
        parts.add(new Part("Tires", 75.99, 120));
    }

    public boolean buyPart(String partName) {
        for (Part part : parts) {
            if (part.getName().equals(partName) && part.getInventory() > 0) {
                part.decrementInventory();
                return true;
            }
        }
        return false;
    }

    public static class Part {
        private final String name;
        private final double price;
        private int inventory;

        public Part(String name, double price, int inventory) {
            this.name = name;
            this.price = price;
            this.inventory = inventory;
        }

        public String getName() {
            return name;
        }

        public int getInventory() {
            return inventory;
        }

        public void decrementInventory() {
            this.inventory--;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Part part = (Part) o;
            return name.equals(part.name);
        }

        @Override
        public int hashCode() {
            return name.hashCode();
        }
    }
}

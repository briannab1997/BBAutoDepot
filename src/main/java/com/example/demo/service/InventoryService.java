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
        parts.add(new Part("Air Filter", 19.99, 150));
        parts.add(new Part("Oil Filter", 15.99, 200));
        parts.add(new Part("Headlights", 59.99, 75));
        parts.add(new Part("Tires", 75.99, 100));
    }

    public static class Part {
        private final String name;
        private final double price;
        private final int inventory;

        public Part(String name, double price, int inventory) {
            this.name = name;
            this.price = price;
            this.inventory = inventory;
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

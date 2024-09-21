package com.example.demo.domain;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    private Map<Part, Integer> items = new HashMap<>();

    public void addPart(Part part) {
        items.put(part, items.getOrDefault(part, 0) + 1);
    }

    public void removePart(Part part) {
        items.remove(part);
    }

    public void decrementPartQuantity(Part part) {
        if (items.containsKey(part)) {
            int currentQuantity = items.get(part);
            if (currentQuantity > 1) {
                items.put(part, currentQuantity - 1);
            } else {
                removePart(part);
            }
        }
    }

    public Map<Part, Integer> getItems() {
        return items;
    }

    public void clear() {
        items.clear();
    }

    public int getTotalQuantity() {
        return items.values().stream().mapToInt(Integer::intValue).sum();
    }
}

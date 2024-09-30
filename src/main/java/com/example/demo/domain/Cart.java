package com.example.demo.domain;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    private Map<Part, Integer> partItems = new HashMap<>();
    private Map<Product, Integer> productItems = new HashMap<>();

    public void addPart(Part part) {
        if (part != null) {
            partItems.put(part, partItems.getOrDefault(part, 0) + 1);
        }
    }

    public void addProduct(Product product) {
        if (product != null) {
            productItems.put(product, productItems.getOrDefault(product, 0) + 1);
        }
    }

    public void removePart(Part part) {
        if (part != null) {
            partItems.remove(part);
        }
    }

    public void removeProduct(Product product) {
        if (product != null) {
            productItems.remove(product);
        }
    }

    public void decrementPartQuantity(Part part) {
        if (part != null && partItems.containsKey(part)) {
            int currentQuantity = partItems.get(part);
            if (currentQuantity > 1) {
                partItems.put(part, currentQuantity - 1);
            } else {
                removePart(part);
            }
        }
    }

    public void decrementProductQuantity(Product product) {
        if (product != null && productItems.containsKey(product)) {
            int currentQuantity = productItems.get(product);
            if (currentQuantity > 1) {
                productItems.put(product, currentQuantity - 1);
            } else {
                removeProduct(product);
            }
        }
    }

    public Map<Part, Integer> getPartItems() {
        return partItems;
    }

    public Map<Product, Integer> getProductItems() {
        return productItems;
    }

    public boolean isEmpty() {
        return partItems.isEmpty() && productItems.isEmpty();
    }

    public void clearCart() {
        partItems.clear();
        productItems.clear();
    }
}

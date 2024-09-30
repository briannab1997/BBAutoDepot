package com.example.demo.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import java.util.Set;
import java.util.Objects;

@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private double price;
    private Integer inventory;
    private Integer minInventory;
    private Integer maxInventory;

    private String companyName; // Add this field
    private String manufacturer; // Add this field

    @ManyToMany
    private Set<Part> parts;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Integer getInventory() {
        return inventory;
    }

    public void setInventory(Integer inventory) {
        this.inventory = inventory;
    }

    public Integer getMinInventory() {
        return minInventory;
    }

    public void setMinInventory(Integer minInventory) {
        this.minInventory = minInventory;
    }

    public Integer getMaxInventory() {
        return maxInventory;
    }

    public void setMaxInventory(Integer maxInventory) {
        this.maxInventory = maxInventory;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public Set<Part> getParts() {
        return parts;
    }

    public void setParts(Set<Part> parts) {
        this.parts = parts;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Double.compare(product.price, price) == 0 &&
                Objects.equals(id, product.id) &&
                Objects.equals(name, product.name) &&
                Objects.equals(inventory, product.inventory) &&
                Objects.equals(minInventory, product.minInventory) &&
                Objects.equals(maxInventory, product.maxInventory) &&
                Objects.equals(companyName, product.companyName) &&
                Objects.equals(manufacturer, product.manufacturer) &&
                Objects.equals(parts, product.parts);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, price, inventory, minInventory, maxInventory, companyName, manufacturer, parts);
    }

    @Override
    public String toString() {
        return String.format("Product{id=%d, name='%s', price=%.2f, inventory=%d, minInventory=%d, maxInventory=%d, companyName='%s', manufacturer='%s', parts=%s}",
                id, name, price, inventory, minInventory, maxInventory, companyName, manufacturer, parts);
    }
}

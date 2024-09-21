package com.example.demo.domain;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "dtype")
public abstract class Part {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private double price;

    @Column(nullable = true)
    private Integer inventory;

    @Column(nullable = true)
    private Integer minInventory;

    @Column(nullable = true)
    private Integer maxInventory;

    @Column(name = "part_type", nullable = false)
    private String partType;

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
        if (minInventory != null && inventory < minInventory) {
            throw new IllegalArgumentException("Inventory cannot be less than the minimum inventory.");
        }
        if (maxInventory != null && inventory > maxInventory) {
            throw new IllegalArgumentException("Inventory cannot exceed the maximum inventory.");
        }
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

    public String getPartType() {
        return partType;
    }

    public void setPartType(String partType) {
        this.partType = partType;
    }

    @Override
    public String toString() {
        return String.format("Part{id=%d, name='%s', price=%.2f, inventory=%d, minInventory=%d, maxInventory=%d, partType='%s'}",
                id, name, price, inventory, minInventory, maxInventory, partType);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Part)) return false;
        Part part = (Part) obj;
        return id != null && id.equals(part.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}

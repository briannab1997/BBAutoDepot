package com.example.demo.domain;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@Entity
@DiscriminatorValue("2")
public class OutsourcedPart extends Part {
    @Column(name = "company_name")
    private String companyName;

    @Column(name = "min_inventory")
    private int minInventory;

    @Column(name = "max_inventory")
    private int maxInventory;

    @Column(name = "inventory")
    private int inventory;

    public OutsourcedPart() {
        super();
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    // MinInventory
    public int getMinInventory() {
        return minInventory;
    }

    public void setMinInventory(int minInventory) {
        this.minInventory = minInventory;
    }

    // MaxInventory
    public int getMaxInventory() {
        return maxInventory;
    }

    public void setMaxInventory(int maxInventory) {
        this.maxInventory = maxInventory;
    }

    public int getInventory() {
        return inventory;
    }

    public void setInventory(int inventory) {
        this.inventory = inventory;
    }

    public void validateInventory() {
        if (this.inventory < this.minInventory) {
            throw new IllegalArgumentException("Inventory is below the minimum limit.");
        }
        if (this.inventory > this.maxInventory) {
            throw new IllegalArgumentException("Inventory exceeds the maximum limit.");
        }
    }
}

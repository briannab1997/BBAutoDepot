package com.example.demo.domain;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("Outsourced")
public class OutsourcedPart extends Part {
    public OutsourcedPart() {
        super();
        this.setPartType("Outsourced");
    }

    @Override
    public String toString() {
        return String.format("OutsourcedPart{companyName='%s', manufacturer='%s', id=%d, name='%s', price=%.2f, inventory=%d, minInventory=%d, maxInventory=%d, partType='%s'}",
                getCompanyName(), getManufacturer(), getId(), getName(), getPrice(), getInventory(), getMinInventory(), getMaxInventory(), getPartType());
    }
}

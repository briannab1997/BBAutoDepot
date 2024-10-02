package com.example.demo.domain;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("InHouse")
public class InhousePart extends Part {
    public InhousePart() {
        super();
        this.setPartType("InHouse");
    }

    @Override
    public String toString() {
        return String.format("InhousePart{manufacturer='%s', companyName='%s', id=%d, name='%s', price=%.2f, inventory=%d, minInventory=%d, maxInventory=%d, partType='%s'}",
                getManufacturer(), getCompanyName(), getId(), getName(), getPrice(), getInventory(), getMinInventory(), getMaxInventory(), getPartType());
    }
}

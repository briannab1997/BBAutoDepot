package com.example.demo.domain;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("InHouse")
public class InhousePart extends Part {
    private String manufacturer;
    private String companyName;

    public InhousePart() {
        super();
        this.setPartType("InHouse");
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    @Override
    public String toString() {
        return "InhousePart{" +
                "manufacturer='" + manufacturer + '\'' +
                ", companyName='" + companyName + '\'' +
                ", " + super.toString() +
                '}';
    }
}

package com.example.demo.domain;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("Outsourced")
public class OutsourcedPart extends Part {
    private String companyName;
    private String manufacturer;

    public OutsourcedPart() {
        super();
        this.setPartType("Outsourced");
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

    @Override
    public String toString() {
        return "OutsourcedPart{" +
                "companyName='" + companyName + '\'' +
                ", manufacturer='" + manufacturer + '\'' +
                ", " + super.toString() +
                '}';
    }
}

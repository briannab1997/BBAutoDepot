package com.example.demo.domain;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("InHouse")
public class InhousePart extends Part {

    private String manufacturer;

    public InhousePart() {
        setPartType("InHouse");
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    @Override
    public String toString() {
        return String.format("InhousePart{manufacturer='%s', %s}", manufacturer, super.toString());
    }
}

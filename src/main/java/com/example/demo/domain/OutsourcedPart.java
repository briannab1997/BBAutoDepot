package com.example.demo.domain;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.util.Objects;

@Entity
@DiscriminatorValue("Outsourced")
public class OutsourcedPart extends Part {

    private String companyName;

    public OutsourcedPart() {
        setPartType("Outsourced");
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    @Override
    public String toString() {
        return String.format("OutsourcedPart{companyName='%s', %s}", companyName, super.toString());
    }
}

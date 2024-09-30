package com.example.demo.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OutsourcedPartTest {
    private OutsourcedPart part;

    @BeforeEach
    void setUp() {
        part = new OutsourcedPart();
        part.setId(1L);
        part.setName("test outsourced part");
        part.setPrice(0.0);
        part.setInventory(0);
        part.setMinInventory(0);
        part.setMaxInventory(0);
        part.setCompanyName("test company");
        part.setManufacturer("test manufacturer");
    }

    @Test
    void testToString() {
        String expected = "OutsourcedPart{companyName='test company', manufacturer='test manufacturer', " +
                "Part{id=1, name='test outsourced part', price=0.00, inventory=0, minInventory=0, maxInventory=0, partType='Outsourced'}}";
        String actual = part.toString();
        assertEquals(expected, actual);
    }
}

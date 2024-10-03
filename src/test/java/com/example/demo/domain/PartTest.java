package com.example.demo.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PartTest {
    private InhousePart part;

    @BeforeEach
    void setUp() {
        part = new InhousePart();
        part.setId(1L);
        part.setName("test inhouse part");
        part.setPrice(0.0);
        part.setInventory(0);
        part.setMinInventory(1);
        part.setMaxInventory(100);
        part.setManufacturer("test manufacturer");
        part.setCompanyName("test company");
    }

    @Test
    void testToString() {
        String expected = "InhousePart{manufacturer='test manufacturer', companyName='test company', id=1, name='test inhouse part', price=0.00, inventory=0, minInventory=1, maxInventory=100, partType='InHouse'}";
        assertEquals(expected, part.toString());
    }

    @Test
    void testInventoryBelowMin() {
        part.setInventory(0);
        assertTrue(part.getInventory() < part.getMinInventory());
    }

    @Test
    void testInventoryAboveMax() {
        part.setInventory(101);
        assertTrue(part.getInventory() > part.getMaxInventory());
    }

    @Test
    void testInventoryInLimits() {
        part.setInventory(50);
        assertTrue(part.getInventory() >= part.getMinInventory() && part.getInventory() <= part.getMaxInventory());
    }
}

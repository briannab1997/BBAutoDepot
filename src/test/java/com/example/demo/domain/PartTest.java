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
        part.setMinInventory(0);
        part.setMaxInventory(100);
        part.setManufacturer("test manufacturer");
        part.setPartType("null");
    }

    @Test
    void testToString() {
        String expected = "InhousePart{manufacturer='test manufacturer', " +
                "Part{id=1, name='test inhouse part', price=0.0, inventory=0, " +
                "minInventory=0, maxInventory=100, partType='null'}}";
        assertEquals(expected, part.toString());
    }

    @Test
    void testSetInventoryBelowMin() {
        part.setMinInventory(10);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            part.setInventory(5);
        });
        assertEquals("Inventory cannot be less than the minimum inventory.", exception.getMessage());
    }

    @Test
    void testSetInventoryAboveMax() {
        part.setMaxInventory(10);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            part.setInventory(15);
        });
        assertEquals("Inventory cannot exceed the maximum inventory.", exception.getMessage());
    }

    @Test
    void testSetInventoryValid() {
        part.setMinInventory(5);
        part.setMaxInventory(15);
        part.setInventory(10);
        assertEquals(10, part.getInventory());
    }
}

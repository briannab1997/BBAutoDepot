package com.example.demo.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InhousePartTest {

    private InhousePart part;

    @BeforeEach
    void setUp() {
        part = new InhousePart();
        part.setId(1L);
        part.setName("test inhouse part");
        part.setPrice(0.0);
        part.setInventory(0);
        part.setMinInventory(0);
        part.setMaxInventory(0);
        part.setPartType("InHouse");
        part.setManufacturer("test manufacturer");
    }

    @Test
    void testToString() {
        String expected = "InhousePart{manufacturer='test manufacturer', Part{id=1, name='test inhouse part', price=0.0, inventory=0, minInventory=0, maxInventory=0, partType='InHouse'}}";
        String actual = part.toString();
        assertEquals(expected, actual);
    }
}

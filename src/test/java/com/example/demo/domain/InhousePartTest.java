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
        part.setManufacturer("test manufacturer");
        part.setCompanyName("test company");
    }

    @Test
    void testToString() {
        String expected = "InhousePart{manufacturer='test manufacturer', companyName='test company', " +
                "Part{id=1, name='test inhouse part', price=0.00, inventory=0, minInventory=0, maxInventory=0, partType='InHouse'}}";
        String actual = part.toString();
        assertEquals(expected, actual);
    }
}

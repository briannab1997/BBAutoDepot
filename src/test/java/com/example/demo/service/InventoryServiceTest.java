package com.example.demo.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class InventoryServiceTest {

    @Autowired
    private InventoryService inventoryService;

    @BeforeEach
    void setUp() {
        inventoryService = new InventoryService();
    }

    @Test
    void contextLoads() {
        Assertions.assertNotNull(inventoryService);
    }

    @Test
    void testBelowMinimum() {
        InventoryService.Part part = new InventoryService.Part("Test Parts", 15.00, 8, 10, 100);
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, part::validateInventory);
        Assertions.assertEquals("Inventory is lower than the minimum limit.", exception.getMessage());
    }

    @Test
    void testAboveMaximum() {
        InventoryService.Part part = new InventoryService.Part("Test Parts", 15.00, 120, 10, 100);
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, part::validateInventory);
        Assertions.assertEquals("Inventory exceeds the maximum limit.", exception.getMessage());
    }
}

package com.example.demo.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ProductTest {

    Product product1;
    Product product2;

    @BeforeEach
    void setUp() {
        product1 = new Product();
        product1.setId(1L);
        product1.setName("Product A");
        product1.setPrice(10.0);

        product2 = new Product();
        product2.setId(1L);
        product2.setName("Product A");
        product2.setPrice(10.0);
    }

    @Test
    void testEquals() {
        assertEquals(product1, product2);
    }

    @Test
    void testHashCode() {
        assertEquals(product1.hashCode(), product2.hashCode());
    }
}

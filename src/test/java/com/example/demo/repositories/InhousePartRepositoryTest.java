package com.example.demo.repositories;

import com.example.demo.domain.InhousePart;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class InhousePartRepositoryTest {

    @Autowired
    private InhousePartRepository inhousePartRepository;

    private InhousePart savedPart;

    @BeforeEach
    public void setUp() {
        InhousePart part = new InhousePart();
        part.setName("Test Inhouse Part");
        part.setPrice(0.00);
        part.setMinInventory(0);
        part.setMaxInventory(100);
        part.setInventory(10);
        part.setManufacturer("Test Manufacturer");
        savedPart = inhousePartRepository.save(part);
    }

    @Test
    public void testSaveAndFind() {
        InhousePart foundPart = inhousePartRepository.findById(savedPart.getId()).orElse(null);
        assertThat(foundPart).isNotNull();
        assertThat(foundPart.getName()).isEqualTo("Test Inhouse Part");
    }
}

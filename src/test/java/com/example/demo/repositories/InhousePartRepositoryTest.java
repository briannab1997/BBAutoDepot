package com.example.demo.repositories;

import com.example.demo.domain.InhousePart;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class InhousePartRepositoryTest {

    @Autowired
    private InhousePartRepository repository;

    @Test
    public void testSaveAndFind() {
        InhousePart part = new InhousePart();
        part.setName("Test Part");
        part.setPrice(10.0);
        part.setInventory(100);
        part.setMinInventory(10);
        part.setMaxInventory(200);
        part.setManufacturer("Test Manufacturer");

        repository.save(part);

        InhousePart foundPart = repository.findById(part.getId()).orElse(null);
        assertThat(foundPart).isNotNull();
        assertThat(foundPart.getName()).isEqualTo("Test Part");
        assertThat(foundPart.getManufacturer()).isEqualTo("Test Manufacturer");
    }
}

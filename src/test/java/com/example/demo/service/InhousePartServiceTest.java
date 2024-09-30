package com.example.demo.service;

import com.example.demo.domain.InhousePart;
import com.example.demo.repositories.InhousePartRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

public class InhousePartServiceTest {

    @Mock
    private InhousePartRepository inhousePartRepository;

    @InjectMocks
    private InhousePartServiceImpl inhousePartService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        InhousePart part = new InhousePart();
        part.setId(1L);
        part.setName("Test Inhouse Part");
        part.setPrice(0.00);
        part.setMinInventory(0);
        part.setMaxInventory(100);
        part.setInventory(10);
        part.setManufacturer("Test Manufacturer");

        when(inhousePartRepository.findById(1L)).thenReturn(java.util.Optional.of(part));
    }

    @Test
    public void testFindById() {
        InhousePart foundPart = inhousePartService.findById(1L);
        assertThat(foundPart).isNotNull();
        assertThat(foundPart.getName()).isEqualTo("Test Inhouse Part");
    }
}

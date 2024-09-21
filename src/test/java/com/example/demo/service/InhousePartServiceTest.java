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
    private InhousePartRepository repository;

    @InjectMocks
    private InhousePartServiceImpl service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testFindById() {
        InhousePart part = new InhousePart();
        part.setId(1L);
        part.setName("Test Part");
        part.setPrice(10.0);
        part.setInventory(100);
        part.setMinInventory(10);
        part.setMaxInventory(200);

        when(repository.findById(1L)).thenReturn(java.util.Optional.of(part));

        InhousePart foundPart = service.findById(1L);
        assertThat(foundPart).isNotNull();
        assertThat(foundPart.getName()).isEqualTo("Test Part");
    }
}

package com.example.demo.controllers;

import com.example.demo.domain.Part;
import com.example.demo.repositories.PartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final PartRepository partRepository;

    @Autowired
    public InventoryController(PartRepository partRepository) {
        this.partRepository = partRepository;
    }

    @GetMapping("/parts")
    public List<Part> getAllParts() {
        return partRepository.findAll();
    }

    @GetMapping("/parts/{id}")
    public Part getPartById(@PathVariable Long id) {
        return partRepository.findById(id).orElse(null);
    }
}

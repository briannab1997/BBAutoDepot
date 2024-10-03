package com.example.demo.service;

import com.example.demo.domain.Part;
import com.example.demo.repositories.PartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PartServiceImpl implements PartService {
    private final PartRepository partRepository;

    @Autowired
    public PartServiceImpl(PartRepository partRepository) {
        this.partRepository = partRepository;
    }

    @Override
    public List<Part> findAll() {
        return new ArrayList<>((List<Part>) partRepository.findAll());
    }

    @Override
    public Part findById(Long id) {
        Optional<Part> result = partRepository.findById(id);
        return result.orElse(null);
    }

    @Override
    public void save(Part part) {
        if (part.getInventory() < part.getMinInventory()) {
            throw new IllegalArgumentException("Inventory cannot be less than the minimum inventory.");
        }
        if (part.getInventory() > part.getMaxInventory()) {
            throw new IllegalArgumentException("Inventory cannot exceed the maximum inventory.");
        }

        partRepository.save(part);
    }

    @Override
    public void deleteById(Long id) {
        partRepository.deleteById(id);
    }

    @Override
    public List<Part> listAll(String keyword) {
        if (keyword != null && !keyword.isEmpty()) {
            return partRepository.findByNameContainingIgnoreCase(keyword);
        }
        return findAll();
    }
}

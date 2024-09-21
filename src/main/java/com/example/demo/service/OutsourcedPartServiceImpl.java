package com.example.demo.service;

import com.example.demo.domain.OutsourcedPart;
import com.example.demo.repositories.OutsourcedPartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OutsourcedPartServiceImpl implements OutsourcedPartService {

    private final OutsourcedPartRepository partRepository;

    @Autowired
    public OutsourcedPartServiceImpl(OutsourcedPartRepository partRepository) {
        this.partRepository = partRepository;
    }

    @Override
    public List<OutsourcedPart> findAll() {
        return new ArrayList<>((List<OutsourcedPart>) partRepository.findAll());
    }

    @Override
    public OutsourcedPart findById(Long id) {
        return partRepository.findById(id).orElse(null);
    }

    @Override
    public void save(OutsourcedPart part) {
        partRepository.save(part);
    }

    @Override
    public void deleteById(Long id) {
        partRepository.deleteById(id);
    }
}

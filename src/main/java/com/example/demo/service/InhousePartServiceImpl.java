package com.example.demo.service;

import com.example.demo.domain.InhousePart;
import com.example.demo.repositories.InhousePartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class InhousePartServiceImpl implements InhousePartService {

    private final InhousePartRepository partRepository;

    @Autowired
    public InhousePartServiceImpl(InhousePartRepository partRepository) {
        this.partRepository = partRepository;
    }

    @Override
    public List<InhousePart> findAll() {
        return new ArrayList<>((List<InhousePart>) partRepository.findAll());
    }

    @Override
    public InhousePart findById(Long id) {
        Optional<InhousePart> result = partRepository.findById(id);
        return result.orElse(null);
    }

    @Override
    public void save(InhousePart part) {
        partRepository.save(part);
    }

    @Override
    public void deleteById(Long id) {
        partRepository.deleteById(id);
    }
}

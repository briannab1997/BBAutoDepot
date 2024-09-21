package com.example.demo.service;

import com.example.demo.domain.InhousePart;

import java.util.List;

public interface InhousePartService {
    List<InhousePart> findAll();
    InhousePart findById(Long id);
    void save(InhousePart part);
    void deleteById(Long id);
}

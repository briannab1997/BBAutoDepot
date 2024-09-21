package com.example.demo.service;

import com.example.demo.domain.OutsourcedPart;

import java.util.List;

public interface OutsourcedPartService {
        List<OutsourcedPart> findAll();
        OutsourcedPart findById(Long id);
        void save(OutsourcedPart part);
        void deleteById(Long id);
}

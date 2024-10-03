package com.example.demo.repositories;

import com.example.demo.domain.Part;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface PartRepository extends CrudRepository<Part, Long> {
    List<Part> findByNameContainingIgnoreCase(String name);
}

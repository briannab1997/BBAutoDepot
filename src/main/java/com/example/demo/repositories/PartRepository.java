package com.example.demo.repositories;

import com.example.demo.domain.Part;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface PartRepository extends CrudRepository<Part, Long> {
    List<Part> findByNameContainingIgnoreCase(String name);

    @Query(value = "SELECT * FROM part WHERE MATCH(name) AGAINST(?1 IN NATURAL LANGUAGE MODE)", nativeQuery = true)
    List<Part> findByNameMatches(String name);
}

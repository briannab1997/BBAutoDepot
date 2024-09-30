package com.example.demo.repositories;

import com.example.demo.domain.Product;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ProductRepository extends CrudRepository<Product, Long> {
    List<Product> findByNameContainingIgnoreCase(String name);

    @Query(value = "SELECT * FROM product WHERE MATCH(name) AGAINST(?1 IN NATURAL LANGUAGE MODE)", nativeQuery = true)
    List<Product> findByNameMatches(String name);
}

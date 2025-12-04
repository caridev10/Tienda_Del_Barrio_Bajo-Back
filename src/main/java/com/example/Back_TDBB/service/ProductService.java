package com.example.Back_TDBB.service;

import java.util.List;
import java.util.Optional;

import com.example.Back_TDBB.model.dto.ProductRequest;
import com.example.Back_TDBB.model.entities.Product;

public interface ProductService {
    List<Product> findAll();
    Optional<Product> findById(Long id);
    Product create(ProductRequest request);
    Product update(Long id, ProductRequest request);
    void delete(Long id);
}


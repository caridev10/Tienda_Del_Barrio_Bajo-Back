package com.example.Back_TDBB.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.Back_TDBB.model.dto.ProductRequest;
import com.example.Back_TDBB.model.entities.Product;
import com.example.Back_TDBB.repository.ProductRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> findAll() {
        return (List<Product>) repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Product> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    @Transactional
    public Product create(ProductRequest request) {
        Product p = new Product();
        p.setName(request.getName());
        p.setDescription(request.getDescription());
        p.setPrice(request.getPrice());
        p.setStock(request.getStock());
        p.setCategory(request.getCategory());
        p.setImageUrl(request.getImageUrl());
        p.setFeatured(request.getFeatured() != null ? request.getFeatured() : false);
        return repository.save(p);
    }

    @Override
    @Transactional
    public Product update(Long id, ProductRequest request) {
        Product p = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));

        if (request.getName() != null) p.setName(request.getName());
        if (request.getDescription() != null) p.setDescription(request.getDescription());
        if (request.getPrice() != null) p.setPrice(request.getPrice());
        if (request.getStock() != null) p.setStock(request.getStock());
        if (request.getCategory() != null) p.setCategory(request.getCategory());
        if (request.getImageUrl() != null) p.setImageUrl(request.getImageUrl());
        if (request.getFeatured() != null) p.setFeatured(request.getFeatured());

        return repository.save(p);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }
}

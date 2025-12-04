package com.example.Back_TDBB.repository;

import org.springframework.data.repository.CrudRepository;

import com.example.Back_TDBB.model.entities.Product;

public interface ProductRepository extends CrudRepository<Product, Long> {
}

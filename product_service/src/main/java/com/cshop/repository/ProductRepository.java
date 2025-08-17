package com.cshop.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.cshop.model.Product;

@Repository
public interface ProductRepository extends MongoRepository<Product, String> {
}

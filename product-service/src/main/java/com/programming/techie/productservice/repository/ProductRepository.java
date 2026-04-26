package com.programming.techie.productservice.repository;

import com.programming.techie.productservice.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

// We extend MongoRepository<Type of Data, Type of ID>
public interface ProductRepository extends MongoRepository<Product, String> {
    // That's it! We now have methods like .save(), .findAll(), .delete() for free.
}
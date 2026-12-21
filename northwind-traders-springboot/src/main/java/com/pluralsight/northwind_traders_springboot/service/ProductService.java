package com.pluralsight.northwind_traders_springboot.service;

import com.pluralsight.northwind_traders_springboot.model.Product;
import com.pluralsight.northwind_traders_springboot.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

// Tells Spring this class handles business logic
@Service
public class ProductService {

    // Stores our repository dependency
    private final ProductRepository productRepository;

    // Constructor dependency injection
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Retrieves every product from the database
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Retrieves a single product using its ID
    public Product getProductById(Integer id) {

        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found"));
    }

    // Searches for products by name, ignoring capitalization
    public List<Product> getProductsByName(String name) {

        return productRepository
                .findByProductNameContainingIgnoreCase(name);
    }
}
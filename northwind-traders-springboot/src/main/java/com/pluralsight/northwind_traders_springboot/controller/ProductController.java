package com.pluralsight.northwind_traders_springboot.controller;

import com.pluralsight.northwind_traders_springboot.model.Product;
import com.pluralsight.northwind_traders_springboot.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

// Tells Spring this class handles REST API requests
@RestController

// Defines the base URL for product endpoints
@RequestMapping("/api/products")
public class ProductController {

    // Stores our service dependency
    private final ProductService productService;

    // Constructor dependency injection
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // GET all products or search using optional filters
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts(

            // Optional category filter
            @RequestParam(required = false) Integer categoryId,

            // Optional product name filter
            @RequestParam(required = false) String name,

            // Optional exact price filter
            @RequestParam(required = false) BigDecimal price,

            // Optional minimum price filter
            @RequestParam(required = false) BigDecimal minPrice,

            // Optional maximum price filter
            @RequestParam(required = false) BigDecimal maxPrice,

            // Optional stock availability filter
            @RequestParam(required = false) Boolean inStock) {

        // If no search parameters are provided, return all products
        if (categoryId == null && name == null && price == null
                && minPrice == null && maxPrice == null && inStock == null) {

            return ResponseEntity.ok(productService.getAllProducts());
        }

        // Otherwise, send the search parameters to the service
        List<Product> products = productService.searchProducts(
                categoryId,
                name,
                price,
                minPrice,
                maxPrice,
                inStock
        );

        // Return the filtered products with HTTP status 200 OK
        return ResponseEntity.ok(products);
    }

    // GET a single product by ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(
            @PathVariable Integer id) {

        // Retrieve the product using its ID
        Product product = productService.getProductById(id);

        // Return the product with HTTP status 200 OK
        return ResponseEntity.ok(product);
    }
}
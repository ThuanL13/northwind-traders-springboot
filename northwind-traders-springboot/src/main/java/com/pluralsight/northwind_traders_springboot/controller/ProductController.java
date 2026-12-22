package com.pluralsight.northwind_traders_springboot.controller;

import com.pluralsight.northwind_traders_springboot.model.Product;
import com.pluralsight.northwind_traders_springboot.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

// Tells Spring this class handles REST API requests
@RestController

// Defines the base URL for our product endpoints
@RequestMapping("/api/products")
public class ProductController {

    // Stores our service dependency
    private final ProductService productService;

    // Constructor dependency injection
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // GET http://localhost:8080/api/products
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {

        // Retrieve all products from the service
        List<Product> products = productService.getAllProducts();

        // Return the products with HTTP status 200 OK
        return ResponseEntity.ok(products);
    }

    // GET http://localhost:8080/api/products/name/cha
    @GetMapping("/name/{name}")
    public ResponseEntity<List<Product>> getProductsByName(
            @PathVariable("name") String name) {

        // Pass the search term to the service
        List<Product> products = productService.getProductsByName(name);

        // Return matching products with HTTP status 200 OK
        return ResponseEntity.ok(products);
    }
    // GET http://localhost:8080/api/products/category/1
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<Product>> getProductsByCategoryId(
            @PathVariable("categoryId") Integer categoryId) {
        // Pass the category ID to the service
        List<Product> products =
                productService.getProductsByCategoryId(categoryId);
        // Return matching products with HTTP status 200 OK
        return ResponseEntity.ok(products);
    }
    // GET http://localhost:8080/api/products/price/18.00
    @GetMapping("/price/{price}")
    public ResponseEntity<List<Product>> getProductsByPrice(
            @PathVariable("price") BigDecimal price) {
        // Pass the price to the service
        List<Product> products = productService.getProductsByPrice(price);

        // Return matching products with HTTP status 200 OK
        return ResponseEntity.ok(products);
    }
    // GET http://localhost:8080/api/products/price/10/30
    @GetMapping("/price/{minPrice}/{maxPrice}")
    public ResponseEntity<List<Product>> getProductsByPriceRange(
            @PathVariable("minPrice") BigDecimal minPrice,
            @PathVariable("maxPrice") BigDecimal maxPrice) {
        // Pass both prices to the service
        List<Product> products =
                productService.getProductsByPriceRange(
                        minPrice, maxPrice);
        // Return matching products with HTTP status 200 OK
        return ResponseEntity.ok(products);
    }
    // GET http://localhost:8080/api/products/price/min/20
    @GetMapping("/price/min/{minPrice}")
    public ResponseEntity<List<Product>> getProductsByMinPrice(
            @PathVariable("minPrice") BigDecimal minPrice) {
        // Pass the minimum price to the service
        List<Product> products =
                productService.getProductsByMinPrice(minPrice);
        // Return matching products
        return ResponseEntity.ok(products);
    }
    // GET http://localhost:8080/api/products/price/max/20
    @GetMapping("/price/max/{maxPrice}")
    public ResponseEntity<List<Product>> getProductsByMaxPrice(
            @PathVariable("maxPrice") BigDecimal maxPrice) {

        // Pass the maximum price to the service
        List<Product> products =
                productService.getProductsByMaxPrice(maxPrice);

        // Return matching products
        return ResponseEntity.ok(products);
    }
    // GET http://localhost:8080/api/products/category/6/price/50/100
    @GetMapping("/category/{categoryId}/price/{minPrice}/{maxPrice}")
    public ResponseEntity<List<Product>> getProductsByCategoryAndPriceRange(
            @PathVariable("categoryId") Integer categoryId,
            @PathVariable("minPrice") BigDecimal minPrice,
            @PathVariable("maxPrice") BigDecimal maxPrice) {
        // Pass all three search parameters to the service
        List<Product> products =
                productService.getProductsByCategoryAndPriceRange(
                        categoryId, minPrice, maxPrice);
        // Return matching products with HTTP status 200 OK
        return ResponseEntity.ok(products);
    }
    // GET http://localhost:8080/api/products/stock/20
    @GetMapping("/stock/{unitsInStock}")
    public ResponseEntity<List<Product>> getProductsByStock(
            @PathVariable("unitsInStock") Short unitsInStock) {

        // Pass the stock quantity to the service
        List<Product> products =
                productService.getProductsByStock(unitsInStock);

        // Return matching products
        return ResponseEntity.ok(products);
    }
    // GET http://localhost:8080/api/products/stock/above/20
    @GetMapping("/stock/above/{unitsInStock}")
    public ResponseEntity<List<Product>> getProductsByStockGreaterThan(
            @PathVariable("unitsInStock") Short unitsInStock) {
        // Pass the minimum stock threshold to the service
        List<Product> products =
                productService.getProductsByStockGreaterThan(unitsInStock);
        // Return matching products
        return ResponseEntity.ok(products);
    }
    // GET a product by ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(
            @PathVariable("id") Integer id) {

        Product product = productService.getProductById(id);

        return ResponseEntity.ok(product);
    }
    // POST - Creates a new product
    @PostMapping
    public ResponseEntity<Product> createProduct(
            @RequestBody Product product) {

        // Send the new product to the service
        Product savedProduct = productService.createProduct(product);

        // Return the saved product with HTTP status 201 Created
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedProduct);
    }
    // PUT - Updates an existing product by ID
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable("id") Integer id,
            @RequestBody Product updatedProduct) {

        // Send the ID and updated information to the service
        Product product = productService.updateProduct(id, updatedProduct);

        // Return the updated product with HTTP status 200 OK
        return ResponseEntity.ok(product);
    }
    // DELETE - Deletes an existing product by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(
            @PathVariable("id") Integer id) {
        // Tell the service to delete the product
        productService.deleteProduct(id);
        // Return HTTP status 204 No Content
        return ResponseEntity.noContent().build();
    }
    // GET http://localhost:8080/api/products/discount
    @GetMapping("/discount")
    public ResponseEntity<Map<String, Object>> getActiveDiscount() {

        // Retrieve the active discount from the service
        Map<String, Object> discount =
                productService.getActiveDiscount();

        // Return the discount with HTTP status 200 OK
        return ResponseEntity.ok(discount);
    }
}

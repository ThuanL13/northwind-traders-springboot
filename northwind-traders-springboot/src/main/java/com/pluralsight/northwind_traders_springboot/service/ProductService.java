package com.pluralsight.northwind_traders_springboot.service;

import com.pluralsight.northwind_traders_springboot.model.Product;
import com.pluralsight.northwind_traders_springboot.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.Locale;
import java.util.stream.Stream;
import java.util.List;

// Tells Spring this class handles business logic
@Service
public class ProductService {

    // Stores our repository dependency
    private final ProductRepository productRepository;

    // Constructor dependency injection
    // Spring automatically supplies the repository
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Retrieves every product from the database
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Retrieves a single product using its ID
    public Product getProductById(Integer id) {

        // Search for the product
        return productRepository.findById(id)

                // Return a 404 error if the product doesn't exist
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found"));
    }
    // BONUS: Search for products using optional filters
    public List<Product> searchProducts(
            Integer categoryId,
            String name,
            BigDecimal price,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            Boolean inStock) {

        // Prevent users from searching with negative prices
        if ((price != null && price.signum() < 0)
                || (minPrice != null && minPrice.signum() < 0)
                || (maxPrice != null && maxPrice.signum() < 0)) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Prices cannot be negative");
        }

        // Make sure the minimum price isn't higher than the maximum
        if (minPrice != null && maxPrice != null
                && minPrice.compareTo(maxPrice) > 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Minimum price cannot exceed maximum price");
        }

        // Retrieve all products and convert the list into a stream
        Stream<Product> products = getAllProducts().stream();

        // Filter by category ID if provided
        if (categoryId != null) {

            products = products.filter(p ->
                    categoryId.equals(p.getCategoryId()));
        }

        // Filter by product name if provided
        if (name != null && !name.isBlank()) {

            // Remove surrounding spaces and convert to lowercase
            String searchName = name.strip().toLowerCase(Locale.ROOT);

            // Keep products whose names contain the search text
            products = products.filter(p ->
                    p.getProductName() != null &&
                            p.getProductName()
                                    .toLowerCase(Locale.ROOT)
                                    .contains(searchName));
        }

        // Exclude missing prices when searching by price
        if (price != null || minPrice != null || maxPrice != null) {

            products = products.filter(p ->
                    p.getUnitPrice() != null);
        }

        // Filter by exact price
        if (price != null) {

            products = products.filter(p ->
                    p.getUnitPrice().compareTo(price) == 0);
        }

        // Filter by minimum price
        if (minPrice != null) {

            products = products.filter(p ->
                    p.getUnitPrice().compareTo(minPrice) >= 0);
        }

        // Filter by maximum price
        if (maxPrice != null) {

            products = products.filter(p ->
                    p.getUnitPrice().compareTo(maxPrice) <= 0);
        }

        // Filter by stock availability
        if (inStock != null) {

            // Exclude products with an unknown stock count
            products = products.filter(p ->
                    p.getUnitsInStock() != null);

            // Show products that are in stock
            if (inStock) {

                products = products.filter(p ->
                        p.getUnitsInStock() > 0);

            } else {

                // Show products that are out of stock
                products = products.filter(p ->
                        p.getUnitsInStock() == 0);
            }
        }

        // Convert the filtered stream back into a list
        return products.toList();
    }
}
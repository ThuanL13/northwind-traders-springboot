package com.pluralsight.northwind_traders_springboot.service;

import com.pluralsight.northwind_traders_springboot.model.Product;
import com.pluralsight.northwind_traders_springboot.repository.ProductRepository;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

// Tells Spring this class handles business logic
@Service
public class ProductService {
// Stores our repository dependency
private final ProductRepository productRepository;
    // Stores our discount service dependency
    private final DiscountService discountService;

    // Constructor dependency injection
    public ProductService(ProductRepository productRepository,
                          DiscountService discountService) {

        this.productRepository = productRepository;
        this.discountService = discountService;

        // Display the active discount
        System.out.println("ProductService is using the "
                + discountService.getName()
                + " discount ("
                + discountService.getPercentage()
                + "%)");
    }
    // Shared error message for stock searches
    private static final String STOCK_SEARCH_ERROR =
            "Stock quantity cannot be negative";

    // GET - Retrieves every product from the database
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // GET - Retrieves a single product using its ID
    public Product getProductById(Integer id) {

        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found"));
    }

    // GET - Searches for products by name, ignoring capitalization
    public List<Product> getProductsByName(String name) {

        return productRepository
                .findByProductNameContainingIgnoreCase(name);
    }
    // GET - Retrieves products belonging to a specific category
    public List<Product> getProductsByCategoryId(Integer categoryId) {
        // Search the database for products matching the category ID
        return productRepository.findByCategoryId(categoryId);
    }
    // GET - Retrieves products with an exact price
    public List<Product> getProductsByPrice(BigDecimal price) {
        // Search the database for products matching the price
        return productRepository.findByUnitPrice(price);
    }
    // GET - Retrieves products within a price range
    public List<Product> getProductsByPriceRange(
            BigDecimal minPrice, BigDecimal maxPrice) {
        // Reuse our validation method
        validatePriceRange(minPrice, maxPrice);

        return productRepository.findByUnitPriceBetween(
                minPrice, maxPrice);
    }
    // GET - Retrieves products at or above a minimum price
    public List<Product> getProductsByMinPrice(BigDecimal minPrice) {
        // Search for products greater than or equal to the minimum
        return productRepository
                .findByUnitPriceGreaterThanEqual(minPrice);
    }
    // GET - Retrieves products at or below a maximum price
    public List<Product> getProductsByMaxPrice(BigDecimal maxPrice) {
        // Search for products less than or equal to the maximum
        return productRepository
                .findByUnitPriceLessThanEqual(maxPrice);
    }
    // GET - Retrieves products by category and price range
    public List<Product> getProductsByCategoryAndPriceRange(
            Integer categoryId,
            BigDecimal minPrice,
            BigDecimal maxPrice) {
        // Reuse our validation method
        validatePriceRange(minPrice, maxPrice);
        return productRepository.findByCategoryIdAndUnitPriceBetween(
                categoryId, minPrice, maxPrice);
    }
    // GET - Retrieves products with an exact stock quantity
    public List<Product> getProductsByStock(Short unitsInStock) {
        // Validate the stock quantity
        validateStock(unitsInStock, STOCK_SEARCH_ERROR);
        return productRepository.findByUnitsInStock(unitsInStock);
    }
    // GET - Retrieves products above a specified stock quantity
    public List<Product> getProductsByStockGreaterThan(Short unitsInStock) {
        // Validate the stock quantity
        validateStock(unitsInStock, STOCK_SEARCH_ERROR);

        return productRepository
                .findByUnitsInStockGreaterThan(unitsInStock);
    }
    // POST - Creates a new product
    public Product createProduct(Product product) {

        // Validate the product before saving
        validate(product);

        // Clear the ID so MySQL automatically generates a new one
        product.setProductId(null);
        try {
            // Save the product and return it with its generated ID
            return productRepository.save(product);
        } catch (DataIntegrityViolationException ex) {
            // Handle database conflicts
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Unable to save product. Check the category ID.",
                    ex);
        }
    }
    // PUT - Updates an existing product
    public Product updateProduct(Integer id, Product updatedProduct) {
        // Find the existing product using its ID
        // Automatically throws a 404 if the product doesn't exist
        Product existingProduct = getProductById(id);

        // Validate the updated product information
        validate(updatedProduct);

        // Update the existing product's name
        existingProduct.setProductName(updatedProduct.getProductName());

        // Update the existing product's category
        existingProduct.setCategoryId(updatedProduct.getCategoryId());

        // Update the existing product's price
        existingProduct.setUnitPrice(updatedProduct.getUnitPrice());

        // Update the existing product's stock quantity
        existingProduct.setUnitsInStock(updatedProduct.getUnitsInStock());

        try {
            // Save the updated product to the database
            return productRepository.save(existingProduct);
        }
        catch (DataIntegrityViolationException ex) {

            // Handle database conflicts
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Unable to update product. Check the category ID.",
                    ex);
        }
    }
    // DELETE - Deletes an existing product by ID
    public void deleteProduct(Integer id) {
        // Find the product using its ID
        // Automatically throws a 404 if it doesn't exist
        Product existingProduct = getProductById(id);

        // Delete the product from the database
        productRepository.delete(existingProduct);
    }
    // Validates product information before saving
    private void validate(Product product) {
        // Retrieve the product name
        String name = product.getProductName();

        // Check that the name exists and is within 40 characters
        if (name == null || name.isBlank() || name.length() > 40) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid product name");
        }
        // Retrieve the product price
        BigDecimal price = product.getUnitPrice();

        // Check that the price fits the database requirements
        if (price == null || price.signum() < 0
                || price.compareTo(new BigDecimal("999999.9999")) > 0
                || price.scale() > 4) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid product price");
        }
        // Reuse our stock validation method
        validateStock(product.getUnitsInStock(), "Invalid stock quantity");
    }
    // Validates that the minimum price does not exceed the maximum
    private void validatePriceRange(BigDecimal minPrice,
                                    BigDecimal maxPrice) {
        if (minPrice.compareTo(maxPrice) > 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Minimum price cannot exceed maximum price");
        }
    }
    // Validates that stock exists and is not negative
    private void validateStock(Short unitsInStock, String errorMessage) {
        if (unitsInStock == null || unitsInStock < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    errorMessage);
        }
    }
    // GET - Retrieves the currently active discount
    public Map<String, Object> getActiveDiscount() {

        return Map.of(
                "name", discountService.getName(),
                "percentage", discountService.getPercentage()
        );
    }
}
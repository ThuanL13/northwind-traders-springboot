package com.pluralsight.northwind_traders_springboot.repository;

import com.pluralsight.northwind_traders_springboot.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

// Product is our entity
// Integer matches the primary key in our Product model
public interface ProductRepository extends JpaRepository<Product, Integer> {

    // Search for products by category ID
    List<Product> findByCategoryId(Integer categoryId);

    // Search for products by name, ignoring capitalization
    List<Product> findByProductNameContainingIgnoreCase(String name);

    // Search for products with an exact price
    List<Product> findByUnitPrice(BigDecimal price);

    // Search for products within a price range
    List<Product> findByUnitPriceBetween(
            BigDecimal minPrice, BigDecimal maxPrice);

    // Search for products at or above a minimum price
    List<Product> findByUnitPriceGreaterThanEqual(BigDecimal minPrice);

    // Search for products at or below a maximum price
    List<Product> findByUnitPriceLessThanEqual(BigDecimal maxPrice);

    // Search by category and price range together
    List<Product> findByCategoryIdAndUnitPriceBetween(
            Integer categoryId,
            BigDecimal minPrice,
            BigDecimal maxPrice);

    // Search for products with a specific stock quantity
    List<Product> findByUnitsInStock(Short unitsInStock);

    // Search for products above a specific stock quantity
    List<Product> findByUnitsInStockGreaterThan(Short unitsInStock);
}
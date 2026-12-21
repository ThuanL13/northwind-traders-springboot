package com.pluralsight.northwind_traders_springboot.model;

import com.fasterxml.jackson.annotation.JsonGetter;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

// Tells Spring that this class represents a database entity
@Entity

// Connects this class to the Products table in MySQL
@Table(name = "Products")
public class Product {

    // Identifies the primary key
    @Id

    // Allows MySQL to automatically generate the ID
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ProductID")
    private Integer productId;

    // Stores the product's name
    @Column(name = "ProductName")
    private String productName;

    // Stores the ID of the category the product belongs to
    @Column(name = "CategoryID")
    private Integer categoryId;

    // Stores the price with accurate decimal values
    @Column(name = "UnitPrice", precision = 10, scale = 4)
    private BigDecimal unitPrice;

    // Stores the number of units available
    @Column(name = "UnitsInStock")
    private Short unitsInStock;

    // Empty constructor required by JPA
    public Product() {
    }

    // Getters and setters

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Short getUnitsInStock() {
        return unitsInStock;
    }

    public void setUnitsInStock(Short unitsInStock) {
        this.unitsInStock = unitsInStock;
    }
    // Display the unit price with two decimal places in JSON
    @JsonGetter("unitPrice")
    public BigDecimal getFormattedUnitPrice() {

        // Prevent a NullPointerException if the price is missing
        if (unitPrice == null) {
            return null;
        }

        // Round the price to two decimal places
        return unitPrice.setScale(2, RoundingMode.HALF_UP);
    }
}
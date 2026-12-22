package com.pluralsight.northwind_traders_springboot.service;

// Defines the methods every discount service must implement
public interface DiscountService {
    // Returns the name of the discount
    String getName();

    // Returns the discount percentage
    double getPercentage();
}
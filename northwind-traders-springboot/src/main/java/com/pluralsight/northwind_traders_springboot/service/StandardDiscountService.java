package com.pluralsight.northwind_traders_springboot.service;

import org.springframework.stereotype.Service;

// Registers this class as a Spring bean
@Service
public class StandardDiscountService implements DiscountService {
    // Returns the standard discount's name
    @Override
    public String getName() {
        return "Standard";
    }
    // Returns a 5% discount
    @Override
    public double getPercentage() {
        return 5.0;
    }
}
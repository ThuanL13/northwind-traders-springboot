package com.pluralsight.northwind_traders_springboot.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

// Registers this class as a Spring bean
@Service

// Makes this the default discount service
@Primary
public class StandardDiscountService implements DiscountService {

    // Returns the discount name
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
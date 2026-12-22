package com.pluralsight.northwind_traders_springboot.service;

import org.springframework.stereotype.Service;

// Registers this class as a Spring bean
@Service
public class HolidayDiscountService implements DiscountService {
    // Returns the holiday discount's name
    @Override
    public String getName() {
        return "Holiday";
    }
    // Returns a 25% discount
    @Override
    public double getPercentage() {
        return 25.0;
    }
}
package com.coffeeshop.config;

import java.util.HashMap;
import java.util.Map;

public class AddOnConfig {
    private static AddOnConfig instance;
    private Map<String, Double> addOnPrices;

    private AddOnConfig() {
        addOnPrices = new HashMap<>();
        addOnPrices.put("с молоком", 0.50);
        addOnPrices.put("с сиропом", 0.75);
        addOnPrices.put("со взбитыми сливками", 1.00);
        System.out.println("AddOnConfig initialized.");
    }

    public static synchronized AddOnConfig getInstance() {
        if (instance == null) {
            instance = new AddOnConfig();
        }
        return instance;
    }

    public double getAddOnPrice(String name) {
        return addOnPrices.getOrDefault(name.toLowerCase(), 0.0);
    }

    public Map<String, Double> getAddOnPrices() {
        return addOnPrices;
    }
}
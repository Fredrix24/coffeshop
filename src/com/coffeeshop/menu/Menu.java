package com.coffeeshop.menu;

import java.util.LinkedHashMap;
import java.util.Map;

public class Menu {
    private Map<String, Double> items = new LinkedHashMap<>();
    public Menu() {
        items.put("Кофе", 2.50); // Отображается как базовая стоимость
        items.put("Чай", 2.00);
        items.put("Эспрессо", 2.20);
        items.put("Капучино", 3.00);
        items.put("Латте", 3.20);
        System.out.println("Menu initialized.");
    }
    public Map<String, Double> getItems() {
        return items;
    }
    public double getItemPrice(String itemName) {
        return items.getOrDefault(itemName, 0.0);
    }
}
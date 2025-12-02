package com.coffeeshop.beverage;

public abstract class Beverage {
    protected String description;
    protected double cost; // Базовая стоимость

    public String getDescription() {
        return description;
    }

    public double getCost() {
        return cost;
    }

    // Рассчитывает стоимость напитка с учетом модификаторов (например, размер)
    public abstract double calculateCost();
}
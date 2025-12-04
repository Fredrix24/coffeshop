package com.coffeeshop.beverage;

public abstract class Beverage {
    protected String description;
    protected double cost;

    public String getDescription() {
        return description;
    }

    public double getCost() {
        return cost;
    }

    public abstract double calculateCost();
}
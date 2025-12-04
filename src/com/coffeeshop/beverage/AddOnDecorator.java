package com.coffeeshop.beverage;

public abstract class AddOnDecorator extends Beverage {
    protected Beverage decoratedBeverage;
    protected String addOnDescription;

    public AddOnDecorator(Beverage decoratedBeverage) {
        this.decoratedBeverage = decoratedBeverage;
    }

    @Override
    public String getDescription() {
        return decoratedBeverage.getDescription() + ", " + addOnDescription;
    }

    @Override
    public abstract double calculateCost();
}
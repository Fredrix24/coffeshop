package com.coffeeshop.beverage;

public class IngredientDecorator extends AddOnDecorator {

    public IngredientDecorator(Beverage decoratedBeverage, String ingredientName, double ingredientCost) {
        super(decoratedBeverage);
        this.addOnDescription = ingredientName;
        this.cost = ingredientCost;
    }

    @Override
    public double calculateCost() {
        return decoratedBeverage.calculateCost() + this.cost;
    }
}
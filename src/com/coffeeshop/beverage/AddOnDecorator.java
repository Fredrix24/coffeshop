package com.coffeeshop.beverage;

// Этот класс должен оставаться абстрактным,
// чтобы IngredientDecorator мог расширять его и предоставлять свою реализацию calculateCost()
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

    // Этот метод должен быть реализован в конкретных декораторах.
    // Здесь он абстрактный.
    @Override
    public abstract double calculateCost();
}
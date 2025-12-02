package com.coffeeshop.beverage;

import com.coffeeshop.config.AddOnConfig; // Импорт для получения цены добавки

public class IngredientDecorator extends AddOnDecorator {

    // Принимаем цену добавки в конструкторе
    public IngredientDecorator(Beverage decoratedBeverage, String ingredientName, double ingredientCost) {
        super(decoratedBeverage);
        this.addOnDescription = ingredientName;
        this.cost = ingredientCost; // Сохраняем стоимость добавки
    }

    @Override
    public double calculateCost() {
        // Стоимость равна стоимости предыдущего напитка + стоимости этой добавки
        return decoratedBeverage.calculateCost() + this.cost;
    }
}
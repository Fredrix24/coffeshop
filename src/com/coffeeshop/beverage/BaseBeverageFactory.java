package com.coffeeshop.beverage;
import com.coffeeshop.config.AddOnConfig;

// Добавлен импорт для списка добавок
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

public class BaseBeverageFactory {
    public Beverage createBeverage(String type) {
        switch (type.toLowerCase()) {
            case "кофе":
                return new Coffee("Кофе", 2.50);
            case "чай":
                return new Tea();
            case "эспрессо":
                return new Coffee("Эспрессо", 2.20);
            case "капучино":
                return new Coffee("Капучино", 3.00);
            case "латте":
                return new Coffee("Латте", 3.20);
            default:
                throw new IllegalArgumentException("Неизвестный тип напитка: " + type);
        }
    }

    // Добавляет ингредиент к напитку, передавая его стоимость
    public Beverage addIngredient(Beverage beverage, String ingredientName) {
        // Получаем стоимость добавки из конфигурации
        double ingredientCost = AddOnConfig.getInstance().getAddOnPrice(ingredientName);
        if (ingredientCost > 0) {
            return new IngredientDecorator(beverage, ingredientName, ingredientCost);
        } else {
            System.out.println("Неизвестная добавка: " + ingredientName);
            return beverage; // Возвращаем исходный напиток, если добавка неизвестна
        }
    }
}
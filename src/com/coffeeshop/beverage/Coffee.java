package com.coffeeshop.beverage;

public class Coffee extends Beverage {
    private String coffeeType; // Например: "Кофе", "Эспрессо", "Капучино", "Латте"
    private String size; // Например: "Маленький", "Средний", "Большой"
    private double sizeMultiplier = 1.0; // Множитель цены в зависимости от размера

    // Конструктор, принимающий тип кофе и базовую цену
    public Coffee(String coffeeType, double baseCost) {
        this.coffeeType = coffeeType;
        this.cost = baseCost;
        this.description = coffeeType; // По умолчанию
        this.size = "Средний"; // По умолчанию
        this.sizeMultiplier = 1.0;
    }

    public void setSize(String size) {
        this.size = size;
        switch (size.toLowerCase()) {
            case "маленький":
                this.sizeMultiplier = 0.8;
                this.description = this.coffeeType + " (Маленький)";
                break;
            case "средний":
                this.sizeMultiplier = 1.0;
                this.description = this.coffeeType + " (Средний)";
                break;
            case "большой":
                this.sizeMultiplier = 1.2;
                this.description = this.coffeeType + " (Большой)";
                break;
            default:
                System.out.println("Неизвестный размер, установлен средний.");
                this.sizeMultiplier = 1.0;
                this.description = this.coffeeType + " (Средний)";
        }
    }

    public String getSize() {
        return size;
    }

    @Override
    public double calculateCost() {
        // Стоимость зависит от базовой цены и множителя размера
        return this.cost * this.sizeMultiplier;
    }

    public String getCoffeeType() {
        return coffeeType;
    }
}
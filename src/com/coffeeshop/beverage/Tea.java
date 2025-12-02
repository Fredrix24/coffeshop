package com.coffeeshop.beverage;

public class Tea extends Beverage {
    private String size; // Например: "Маленький", "Средний", "Большой"
    private double sizeMultiplier = 1.0;

    public Tea() {
        this.description = "Чай";
        this.cost = 2.00;
        this.size = "Средний"; // По умолчанию
        this.sizeMultiplier = 1.0;
    }

    public void setSize(String size) {
        this.size = size;
        switch (size.toLowerCase()) {
            case "маленький":
                this.sizeMultiplier = 0.8;
                this.description = "Чай (Маленький)";
                break;
            case "средний":
                this.sizeMultiplier = 1.0;
                this.description = "Чай (Средний)";
                break;
            case "большой":
                this.sizeMultiplier = 1.2;
                this.description = "Чай (Большой)";
                break;
            default:
                System.out.println("Неизвестный размер, установлен средний.");
                this.sizeMultiplier = 1.0;
                this.description = "Чай (Средний)";
        }
    }

    public String getSize() {
        return size;
    }

    @Override
    public double calculateCost() {
        return this.cost * this.sizeMultiplier;
    }
}
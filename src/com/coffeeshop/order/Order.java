package com.coffeeshop.order;

import com.coffeeshop.beverage.Beverage;

// Убрана зависимость от java.util.UUID
// import java.util.UUID;

public class Order {
    private static int nextOrderId = 1; // Статический счетчик для ID

    private String orderId;
    private Beverage beverage;
    private String serviceType; // "В зале" или "На вынос"
    private double finalPrice; // Теперь поле для итоговой стоимости

    public Order() {
        this.orderId = String.valueOf(nextOrderId++); // Используем счетчик
        this.serviceType = "В зале"; // По умолчанию
    }

    public String getOrderId() { return orderId; }
    public Beverage getBeverage() { return beverage; }
    public void setBeverage(Beverage beverage) { this.beverage = beverage; }
    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }
    public double getFinalPrice() { return finalPrice; } // Геттер для финальной стоимости

    public void calculateFinalPrice() {
        if (this.beverage != null) {
            this.finalPrice = this.beverage.calculateCost();
        } else {
            this.finalPrice = 0.0;
        }
    }

    public void processOrder() {
        if (this.beverage == null) {
            System.out.println("Невозможно обработать заказ: напиток не установлен.");
            return;
        }
        calculateFinalPrice();
        System.out.println("Заказ " + orderId + " оформлен. Напиток: " + this.beverage.getDescription() + ", Стоимость: $" + String.format("%.2f", this.finalPrice));
    }

    public void pay() { /* Имитация оплаты */ }
    public void complete() { /* Имитация завершения */ }
    public void cancel() { /* Имитация отмены */ }
}
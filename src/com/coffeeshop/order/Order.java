package com.coffeeshop.order;

import com.coffeeshop.beverage.Beverage;

public class Order {
    private static int nextOrderId = 1;

    private String orderId;
    private Beverage beverage;
    private String serviceType;
    private double finalPrice;

    public Order() {
        this.orderId = String.valueOf(nextOrderId++);
        this.serviceType = "В зале";
    }

    public String getOrderId() { return orderId; }
    public Beverage getBeverage() { return beverage; }
    public void setBeverage(Beverage beverage) { this.beverage = beverage; }
    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }
    public double getFinalPrice() { return finalPrice; }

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
}
package com.coffeeshop.order.orderbuilder;

import com.coffeeshop.beverage.Beverage;
import com.coffeeshop.beverage.BaseBeverageFactory;
import com.coffeeshop.order.Order;
import com.coffeeshop.beverage.Coffee; // Импорт Coffee
import com.coffeeshop.beverage.Tea;   // Импорт Tea

public class ConcreteBeverageOrderBuilder implements BeverageOrderBuilder {
    private Beverage baseBeverage;
    private Beverage customizedBeverage;
    private BaseBeverageFactory beverageFactory = new BaseBeverageFactory();
    private String serviceType = "В зале";

    @Override
    public BeverageOrderBuilder setBeverage(Beverage beverage) {
        this.baseBeverage = beverage;
        this.customizedBeverage = beverage;
        return this;
    }

    @Override
    public BeverageOrderBuilder addAddOn(String addOnType) {
        if (baseBeverage == null) {
            throw new IllegalStateException("Сначала нужно установить базовый напиток.");
        }
        this.customizedBeverage = beverageFactory.addIngredient(this.customizedBeverage, addOnType);
        return this;
    }

    @Override
    public BeverageOrderBuilder setSize(String size) {
        // Исправлено: Теперь проверяем instanceof и для Coffee, и для Tea
        if (this.customizedBeverage instanceof Coffee) {
            Coffee coffee = (Coffee) this.customizedBeverage;
            coffee.setSize(size);
        } else if (this.customizedBeverage instanceof Tea) {
            Tea tea = (Tea) this.customizedBeverage;
            tea.setSize(size);
        }
        else {
            System.out.println("Выбор размера доступен только для кофе и чая.");
        }
        return this;
    }

    @Override
    public BeverageOrderBuilder setServiceType(String serviceType) {
        this.serviceType = serviceType;
        return this;
    }

    @Override
    public Order build() {
        if (baseBeverage == null) {
            throw new IllegalStateException("Базовый напиток должен быть установлен.");
        }
        Order order = new Order();
        order.setBeverage(this.customizedBeverage);
        order.setServiceType(this.serviceType);
        return order;
    }
}
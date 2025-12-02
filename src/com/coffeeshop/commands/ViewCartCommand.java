package com.coffeeshop.commands;

import com.coffeeshop.ui.CoffeeShopApp;

public class ViewCartCommand implements Command {
    @Override
    public boolean execute() {
        System.out.println("\n--- Ваша Корзина ---");
        if (CoffeeShopApp.getInstance().getAllOrders().isEmpty()) {
            System.out.println("Ваша корзина пуста.");
        } else {
            CoffeeShopApp.getInstance().getAllOrders().forEach((id, order) -> {
                if (order.getBeverage() != null) {
                    System.out.printf("ID заказа: %s, Напиток: %s, Стоимость: $%.2f%n",
                            id, order.getBeverage().getDescription(), order.getBeverage().calculateCost());
                }
            });
        }
        System.out.println("--------------------\n");
        return true;
    }

    @Override
    public boolean undo() {
        System.out.println("Команда 'Просмотр корзины' не может быть отменена.");
        return false;
    }
}
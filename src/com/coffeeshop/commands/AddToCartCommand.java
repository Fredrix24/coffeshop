package com.coffeeshop.commands;

import com.coffeeshop.order.Order;
import com.coffeeshop.ui.CoffeeShopApp;

public class AddToCartCommand implements UndoableCommand {
    private Order order;

    public AddToCartCommand(Order order) {
        this.order = order;
    }

    @Override
    public boolean execute() {
        if (order != null && order.getBeverage() != null) {
            System.out.println("Добавляем в корзину: " + order.getBeverage().getDescription());
            CoffeeShopApp.getInstance().addOrder(order);
            return true;
        }
        System.out.println("Ошибка: Невозможно добавить пустой заказ или заказ без напитка.");
        return false;
    }

    @Override
    public boolean undo() {
        if (order != null && CoffeeShopApp.getInstance().getOrder(order.getOrderId()) != null) {
            System.out.println("Удаляем из корзины: " + order.getBeverage().getDescription());
            CoffeeShopApp.getInstance().getAllOrders().remove(order.getOrderId());
            return true;
        }
        System.out.println("Ошибка: Невозможно отменить добавление, заказ уже удален или отсутствует.");
        return false;
    }
}
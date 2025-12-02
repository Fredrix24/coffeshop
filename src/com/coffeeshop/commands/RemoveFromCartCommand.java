package com.coffeeshop.commands;

import com.coffeeshop.order.Order;
import com.coffeeshop.ui.CoffeeShopApp;

public class RemoveFromCartCommand implements UndoableCommand {
    private String orderId;
    private Order removedOrder;

    public RemoveFromCartCommand(String orderId) {
        this.orderId = orderId;
    }

    @Override
    public boolean execute() {
        removedOrder = CoffeeShopApp.getInstance().getOrder(orderId);
        if (removedOrder != null) {
            System.out.println("Удаляем заказ из корзины: " + orderId);
            CoffeeShopApp.getInstance().getAllOrders().remove(orderId);
            return true;
        }
        System.out.println("Заказ с ID " + orderId + " не найден в корзине.");
        return false;
    }

    @Override
    public boolean undo() {
        if (removedOrder != null) {
            System.out.println("Восстанавливаем заказ в корзине: " + orderId);
            CoffeeShopApp.getInstance().addOrder(removedOrder);
            return true;
        }
        System.out.println("Ошибка: Невозможно восстановить заказ, он не был удален ранее.");
        return false;
    }
}
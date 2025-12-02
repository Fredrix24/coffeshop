package com.coffeeshop.commands;

import com.coffeeshop.order.Order;
import com.coffeeshop.ui.CoffeeShopApp;

public class CheckoutCommand implements UndoableCommand {
    private String orderId;
    private Order order;

    public CheckoutCommand(String orderId) {
        this.orderId = orderId;
    }

    @Override
    public boolean execute() {
        order = CoffeeShopApp.getInstance().getOrder(orderId);
        if (order != null) {
            if (CoffeeShopApp.getInstance().getOrder(orderId) == null) {
                System.out.println("Заказ " + orderId + " больше не в корзине.");
                return false;
            }

            System.out.println("Оформляем заказ: " + orderId);
            order.processOrder(); // Теперь processOrder() рассчитывает и выводит стоимость

            CoffeeShopApp.getInstance().getAllOrders().remove(orderId); // Удаляем из корзины
            CoffeeShopApp.getInstance().showOrderPreview(order); // Показываем предпросмотр
            return true;
        } else {
            System.out.println("Заказ с ID " + orderId + " не найден для оформления.");
            return false;
        }
    }

    @Override
    public boolean undo() {
        System.out.println("Отмена оформления заказа не поддерживается.");
        return false;
    }
}
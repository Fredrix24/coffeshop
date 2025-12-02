package com.coffeeshop.ui;

import com.coffeeshop.beverage.Beverage;
import com.coffeeshop.beverage.BaseBeverageFactory;
import com.coffeeshop.order.Order;
import com.coffeeshop.order.orderbuilder.ConcreteBeverageOrderBuilder;
import com.coffeeshop.commands.*;
import com.coffeeshop.config.AddOnConfig;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ConsoleUI {
    private Scanner scanner;
    private CoffeeShopApp app;

    public ConsoleUI() {
        this.scanner = new Scanner(System.in);
        this.app = CoffeeShopApp.getInstance();
    }

    public void start() {
        System.out.println("Добро пожаловать в CoffeeShop!");

        while (true) {
            printMainMenu();
            System.out.print("Введите ваш выбор: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    makeOrder();
                    break;
                case "2":
                    viewCart();
                    break;
                case "3":
                    checkout();
                    break;
                // case "4": // Кнопка "Отменить Действие" удалена
                //     undoLastAction();
                //     break;
                case "4": // Теперь выход 5-й пункт, а этот - 4-й
                    System.out.println("Спасибо за посещение CoffeeShop!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Неверный выбор. Пожалуйста, попробуйте снова.");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\n--- Главное Меню ---");
        System.out.println("1. Сделать заказ");
        System.out.println("2. Посмотреть корзину");
        System.out.println("3. Оформить заказ (Checkout)");
        // System.out.println("4. Отменить последнее действие"); // Удалено
        System.out.println("4. Выход"); // Новый пункт меню
        System.out.println("--------------------");
    }

    private void makeOrder() {
        System.out.println("\n--- Сделать заказ ---");

        // Выбор напитка
        System.out.println("Выберите напиток:");
        List<Map.Entry<String, Double>> menuItems = new ArrayList<>(app.getMenu().getItems().entrySet());
        for (int i = 0; i < menuItems.size(); i++) {
            Map.Entry<String, Double> item = menuItems.get(i);
            System.out.println((i + 1) + ". " + item.getKey() + " (Базовая стоимость: $" + String.format("%.2f", item.getValue()) + ")");
        }
        System.out.print("Введите номер напитка: ");
        int beverageChoice = getIntInput();
        Beverage baseBeverage = null;
        if (beverageChoice >= 1 && beverageChoice <= menuItems.size()) {
            baseBeverage = app.getBeverageFactory().createBeverage(menuItems.get(beverageChoice - 1).getKey());
        } else {
            System.out.println("Неверный выбор напитка.");
            return;
        }

        ConcreteBeverageOrderBuilder builder = app.getOrderBuilder();
        builder.setBeverage(baseBeverage);

        // Выбор размера (для кофе и чая)
        if (baseBeverage instanceof com.coffeeshop.beverage.Coffee || baseBeverage instanceof com.coffeeshop.beverage.Tea) {
            System.out.println("Выберите размер:");
            System.out.println("1. Маленький");
            System.out.println("2. Средний");
            System.out.println("3. Большой");
            System.out.print("Введите номер размера: ");
            int sizeChoice = getIntInput();
            String size = "";
            switch (sizeChoice) {
                case 1: size = "маленький"; break;
                case 2: size = "средний"; break;
                case 3: size = "большой"; break;
                default: System.out.println("Неверный выбор размера, используется средний."); size = "средний";
            }
            builder.setSize(size);
        }

        // Выбор добавок
        System.out.println("Выберите добавки (введите номера через запятую, или 'нет'):");
        List<String> availableAddOns = new ArrayList<>(AddOnConfig.getInstance().getAddOnPrices().keySet());
        for (int i = 0; i < availableAddOns.size(); i++) {
            System.out.println((i + 1) + ". " + availableAddOns.get(i) + " ($" + String.format("%.2f", AddOnConfig.getInstance().getAddOnPrice(availableAddOns.get(i))) + ")");
        }
        System.out.print("Ваш выбор: ");
        String addOnInput = scanner.nextLine();

        if (!addOnInput.equalsIgnoreCase("нет")) {
            String[] addOnChoices = addOnInput.split(",");
            for (String choice : addOnChoices) {
                try {
                    int addOnIndex = Integer.parseInt(choice.trim());
                    if (addOnIndex >= 1 && addOnIndex <= availableAddOns.size()) {
                        builder.addAddOn(availableAddOns.get(addOnIndex - 1));
                    } else {
                        System.out.println("Неверный номер добавки: " + addOnIndex);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Неверный формат ввода для добавок.");
                }
            }
        }

        // Выбор типа обслуживания
        System.out.println("Выберите тип обслуживания:");
        System.out.println("1. В зале");
        System.out.println("2. На вынос");
        System.out.print("Введите номер: ");
        int serviceTypeChoice = getIntInput();
        String serviceType = "";
        switch (serviceTypeChoice) {
            case 1: serviceType = "В зале"; break;
            case 2: serviceType = "На вынос"; break;
            default: System.out.println("Неверный выбор типа обслуживания, используется 'В зале'."); serviceType = "В зале";
        }
        builder.setServiceType(serviceType);

        Order order = builder.build();
        Command command = new AddToCartCommand(order);
        app.executeCommand(command);
        System.out.println("Добавлено в корзину. Ваш заказ: " + order.getOrderId());
    }

    private void viewCart() {
        Command command = new ViewCartCommand();
        app.executeCommand(command);
    }

    private void checkout() {
        System.out.print("Введите ID заказа, который хотите оформить: ");
        String orderId = scanner.nextLine();
        Command command = new CheckoutCommand(orderId);
        app.executeCommand(command);
    }

    // Метод undoLastAction удален
    // private void undoLastAction() { app.undoLastCommand(); }

    // Метод предпросмотра заказа теперь показывает цены
    public void showOrderPreview(Order order) {
        System.out.println("\n--- Предпросмотр Заказа ---");
        System.out.println("ID Заказа: " + order.getOrderId());
        if (order.getBeverage() != null) {
            System.out.println("Напиток: " + order.getBeverage().getDescription());
            System.out.println("Стоимость: $" + String.format("%.2f", order.getBeverage().calculateCost()));
        }
        System.out.println("Тип обслуживания: " + order.getServiceType());
        System.out.println("-------------------------\n");
    }

    // Вспомогательный метод для получения целочисленного ввода
    private int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.println("Пожалуйста, введите число.");
            scanner.next(); // Очистить некорректный ввод
            System.out.print("Введите число: ");
        }
        int input = scanner.nextInt();
        scanner.nextLine(); // Потребление новой строки после чтения числа
        return input;
    }
}
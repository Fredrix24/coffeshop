package com.coffeeshop.ui;

import com.coffeeshop.beverage.BaseBeverageFactory;
import com.coffeeshop.order.Order;
import com.coffeeshop.order.orderbuilder.ConcreteBeverageOrderBuilder;
import com.coffeeshop.commands.Command;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.LinkedHashMap;

public class CoffeeShopApp {
    private static CoffeeShopApp instance;
    private AppConfig appConfig;
    private Menu menu;
    private BaseBeverageFactory beverageFactory;
    private ConcreteBeverageOrderBuilder orderBuilder;

    private Map<String, Order> orders = new HashMap<>();
    private Stack<Command> commandHistory = new Stack<>();

    public static class AppConfig {
        private static AppConfig instance;
        private AppConfig() { System.out.println("AppConfig initialized."); }
        public static synchronized AppConfig getInstance() {
            if (instance == null) { instance = new AppConfig(); }
            return instance;
        }
    }

    public static class MenuRepository {
        private static MenuRepository instance;
        private MenuRepository() { System.out.println("MenuRepository initialized."); }
        public static synchronized MenuRepository getInstance() {
            if (instance == null) { instance = new MenuRepository(); }
            return instance;
        }
        public Menu getMenu() { return new Menu(); }
    }

    public static class Menu {
        private Map<String, Double> items = new LinkedHashMap<>();
        public Menu() {
            items.put("Кофе", 2.50);
            items.put("Чай", 2.00);
            items.put("Эспрессо", 2.20);
            items.put("Капучино", 3.00);
            items.put("Латте", 3.20);
            System.out.println("Menu initialized.");
        }
        public Map<String, Double> getItems() { return items; }
        public double getItemPrice(String itemName) { return items.getOrDefault(itemName, 0.0); }
    }

    private CoffeeShopApp() {
        this.appConfig = AppConfig.getInstance();
        this.menu = MenuRepository.getInstance().getMenu();
        this.beverageFactory = new BaseBeverageFactory();
        this.orderBuilder = new ConcreteBeverageOrderBuilder();
        System.out.println("CoffeeShopApp initialized.");
    }

    public static synchronized CoffeeShopApp getInstance() {
        if (instance == null) {
            instance = new CoffeeShopApp();
        }
        return instance;
    }

    public Menu getMenu() { return menu; }
    public BaseBeverageFactory getBeverageFactory() { return beverageFactory; }
    public ConcreteBeverageOrderBuilder getOrderBuilder() { return orderBuilder; }

    public void addOrder(Order order) { orders.put(order.getOrderId(), order); }
    public Order getOrder(String orderId) { return orders.get(orderId); }

    public void executeCommand(Command command) {
        command.execute();
    }

    public Map<String, Order> getAllOrders() { return orders; }

    public void showOrderPreview(Order order) {
        ConsoleUI ui = new ConsoleUI();
        ui.showOrderPreview(order);
    }

    public static void main(String[] args) {
        ConsoleUI ui = new ConsoleUI();
        ui.start();
    }
}
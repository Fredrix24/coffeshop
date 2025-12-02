package com.coffeeshop.menu;

public class MenuRepository {
    private static MenuRepository instance;
    private MenuRepository() {
        System.out.println("MenuRepository initialized.");
    }
    public static synchronized MenuRepository getInstance() {
        if (instance == null) {
            instance = new MenuRepository();
        }
        return instance;
    }
    public Menu getMenu() {
        return new Menu();
    }
}
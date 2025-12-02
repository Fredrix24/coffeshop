package com.coffeeshop.order.orderbuilder;

import com.coffeeshop.beverage.Beverage;
import com.coffeeshop.order.Order;

public interface BeverageOrderBuilder {
    BeverageOrderBuilder setBeverage(Beverage beverage);
    BeverageOrderBuilder addAddOn(String addOnType);
    BeverageOrderBuilder setSize(String size);
    BeverageOrderBuilder setServiceType(String serviceType);
    Order build();
}
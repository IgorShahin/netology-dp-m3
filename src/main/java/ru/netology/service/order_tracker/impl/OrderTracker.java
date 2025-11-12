package ru.netology.service.order_tracker.impl;

import ru.netology.core.enums.OrderStatus;
import ru.netology.model.Order;
import ru.netology.service.order_tracker.intf.IOrderTracker;

import java.util.HashMap;
import java.util.Map;

public class OrderTracker implements IOrderTracker {
    private final Map<String, Order> orders;

    public OrderTracker() {
        this.orders = new HashMap<>();
    }

    public void addOrder(Order order) {
        orders.put(order.getOrderId(), order);
    }

    @Override
    public void updateOrderStatus(Order order, OrderStatus newStatus) {
        order.setStatus(newStatus);
    }

    @Override
    public String trackOrder(String orderId) {
        Order order = orders.get(orderId);
        if (order == null) {
            return "Заказ не найден";
        }
        return order.toString();
    }

    public Order getOrder(String orderId) {
        return orders.get(orderId);
    }
}

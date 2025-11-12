package ru.netology.model;

import ru.netology.core.enums.OrderStatus;
import ru.netology.core.utils.Constants;

public class Order {
    private final String orderId;
    private final ShoppingCart cart;
    private OrderStatus status;

    public Order(String orderId, ShoppingCart cart) {
        this.orderId = orderId;
        this.cart = cart;
        this.status = OrderStatus.CREATED;
    }

    public String getOrderId() {
        return orderId;
    }

    public ShoppingCart getCart() {
        return cart;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format("Заказ №%s [%s] - Сумма: %.2f %s",
                orderId, status, cart.getTotalPrice(), Constants.CURRENCY);
    }
}

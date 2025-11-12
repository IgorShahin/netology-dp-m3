package ru.netology.service.order_tracker.intf;

import ru.netology.core.enums.OrderStatus;
import ru.netology.model.Order;

public interface IOrderTracker {
    void updateOrderStatus(Order order, OrderStatus newStatus);

    String trackOrder(String orderId);
}

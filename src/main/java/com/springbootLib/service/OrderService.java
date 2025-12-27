package com.springbootLib.service;

import org.springframework.stereotype.Service;

import com.springbootLib.models.OrderHeader;
import com.springbootLib.models.OrderItem;

@Service
public interface OrderService {

    // Create Order
    OrderHeader createOrder(OrderHeader orderHeader);

    // Get Order
    OrderHeader getOrderById(Integer orderId);

    // Update Order (shipping / billing contact)
    OrderHeader updateOrder(Integer orderId, OrderHeader orderHeader);

    // Delete Order
    void deleteOrder(Integer orderId);

    // Order Items
    OrderItem addOrderItem(Integer orderId, OrderItem orderItem);

    OrderItem updateOrderItem(
            Integer orderId,
            Integer orderItemSeqId,
            OrderItem orderItem
    );

    void deleteOrderItem(Integer orderId, Integer orderItemSeqId);
}

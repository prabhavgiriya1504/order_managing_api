package com.springbootLib.controller;


import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.springbootLib.models.OrderHeader;
import com.springbootLib.models.OrderItem;
import com.springbootLib.service.OrderService;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

	@Autowired
    private OrderService orderService;

    
    // 1. CREATE ORDER
    
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<OrderHeader> createOrder(
            @RequestBody OrderHeader orderHeader) {

        OrderHeader createdOrder = orderService.createOrder(orderHeader);
        return new ResponseEntity<>(createdOrder, HttpStatus.CREATED);
    }

   
    // 2. GET ORDER DETAILS
   
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderHeader> getOrderById(
            @PathVariable Integer orderId) {

        OrderHeader order = orderService.getOrderById(orderId);
        return ResponseEntity.ok(order);
    }

    // 3. UPDATE ORDER (Shipping / Billing Contact)
    
    @PutMapping("/{orderId}")
    public ResponseEntity<OrderHeader> updateOrder(
            @PathVariable Integer orderId,
            @RequestBody OrderHeader orderHeader) {

        OrderHeader updatedOrder =
                orderService.updateOrder(orderId, orderHeader);

        return ResponseEntity.ok(updatedOrder);
    }

    // 4. DELETE ORDER
    
    @DeleteMapping("/{orderId}")
    public ResponseEntity<Void> deleteOrder(
            @PathVariable Integer orderId) {

        orderService.deleteOrder(orderId);
        return ResponseEntity.noContent().build();
    }

    // 5. ADD ORDER ITEM
    @PostMapping("/{orderId}/items")
    public ResponseEntity<OrderItem> addOrderItem(
            @PathVariable Integer orderId,
            @RequestBody OrderItem orderItem) {

        OrderItem createdItem =
                orderService.addOrderItem(orderId, orderItem);

        return new ResponseEntity<>(createdItem, HttpStatus.CREATED);
    }

    // 6. UPDATE ORDER ITEM
    @PutMapping("/{orderId}/items/{orderItemSeqId}")
    public ResponseEntity<OrderItem> updateOrderItem(
            @PathVariable Integer orderId,
            @PathVariable Integer orderItemSeqId,
            @RequestBody OrderItem orderItem) {

        OrderItem updatedItem =
                orderService.updateOrderItem(orderId, orderItemSeqId, orderItem);

        return ResponseEntity.ok(updatedItem);
    }

   
    // 7. DELETE ORDER ITEM
    @DeleteMapping("/{orderId}/items/{orderItemSeqId}")
    public ResponseEntity<Void> deleteOrderItem(
            @PathVariable Integer orderId,
            @PathVariable Integer orderItemSeqId) {

        orderService.deleteOrderItem(orderId, orderItemSeqId);
        return ResponseEntity.noContent().build();
    }
}


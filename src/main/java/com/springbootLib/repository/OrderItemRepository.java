package com.springbootLib.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springbootLib.models.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Integer> {

}

package com.springbootLib.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.springbootLib.models.OrderHeader;

public interface OrderHeaderRepository extends JpaRepository<OrderHeader, Integer> {
}

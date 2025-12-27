package com.springbootLib.response;

import java.time.LocalDate;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderResponse {
    private Long orderId;
    private LocalDate orderDate;
    private Long customerId;
}

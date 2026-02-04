package com.thekuzea.sandbox.quartz.csv;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class OrderDto {

    int orderId;

    String customerName;

    String product;

    int quantity;

    double price;

    String orderDate;

    String status;
}

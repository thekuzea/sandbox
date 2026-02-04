package com.thekuzea.sandbox.statemachine.order.service;

import java.util.List;

import com.thekuzea.sandbox.statemachine.order.dto.OrderCancellationDto;
import com.thekuzea.sandbox.statemachine.order.dto.OrderDto;

public interface OrderService {

    List<OrderDto> getOrders(int offset, int limit);

    OrderDto getOrderById(final String orderId);

    String createOrder(final OrderDto orderDto);

    void cancelOrder(final OrderCancellationDto orderCancellationDto);

    void validateOrder(final String orderId);

    void requestPaymentForOrder(final String orderId);

    void receivePaymentForOrder(final String orderId);

    void shipOrder(final String orderId);

    void deliverOrder(final String orderId);
}

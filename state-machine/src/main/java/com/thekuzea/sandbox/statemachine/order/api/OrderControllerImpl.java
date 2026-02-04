package com.thekuzea.sandbox.statemachine.order.api;

import java.util.List;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import com.thekuzea.sandbox.statemachine.order.dto.OrderCancellationDto;
import com.thekuzea.sandbox.statemachine.order.dto.OrderDto;
import com.thekuzea.sandbox.statemachine.order.service.OrderService;

@RestController
@RequiredArgsConstructor
public class OrderControllerImpl implements OrderController {

    private final OrderService orderService;

    @Override
    public List<OrderDto> getAll(final int offset, final int limit) {
        return orderService.getOrders(offset, limit);
    }

    @Override
    public OrderDto getOrderById(final String orderId) {
        return orderService.getOrderById(orderId);
    }

    @Override
    public void createOrder(final OrderDto orderDto, final HttpServletResponse response) {
        final String orderId = orderService.createOrder(orderDto);
        response.addHeader("x-order-id", orderId);
    }

    @Override
    public void cancelOrder(final OrderCancellationDto orderCancellationDto) {
        orderService.cancelOrder(orderCancellationDto);
    }

    @Override
    public void validateOrder(final String orderId) {
        orderService.validateOrder(orderId);
    }

    @Override
    public void requestPaymentForOrder(final String orderId) {
        orderService.requestPaymentForOrder(orderId);
    }

    @Override
    public void receivePaymentForOrder(final String orderId) {
        orderService.receivePaymentForOrder(orderId);
    }

    @Override
    public void shipOrder(final String orderId) {
        orderService.shipOrder(orderId);
    }

    @Override
    public void deliverOrder(final String orderId) {
        orderService.deliverOrder(orderId);
    }
}

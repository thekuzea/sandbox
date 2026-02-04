package com.thekuzea.sandbox.statemachine.order.service;

import java.sql.Timestamp;
import java.time.Clock;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Supplier;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.thekuzea.sandbox.statemachine.order.sm.engine.service.OrderStateMachineService;
import com.thekuzea.sandbox.statemachine.order.exception.OrderNotFoundException;
import com.thekuzea.sandbox.statemachine.order.mapper.OrderMapper;
import com.thekuzea.sandbox.statemachine.order.persistence.model.Order;
import com.thekuzea.sandbox.statemachine.order.dto.OrderCancellationDto;
import com.thekuzea.sandbox.statemachine.order.dto.OrderDto;
import com.thekuzea.sandbox.statemachine.order.persistence.model.OrderState;
import com.thekuzea.sandbox.statemachine.order.persistence.OrderRepository;
import com.thekuzea.sandbox.statemachine.support.DateUtils;

import static com.thekuzea.sandbox.statemachine.order.sm.engine.OrderEvent.CANCEL_ORDER;
import static com.thekuzea.sandbox.statemachine.order.sm.engine.OrderEvent.DELIVER_ORDER;
import static com.thekuzea.sandbox.statemachine.order.sm.engine.OrderEvent.PAYMENT_RECEIVED;
import static com.thekuzea.sandbox.statemachine.order.sm.engine.OrderEvent.REQUEST_PAYMENT;
import static com.thekuzea.sandbox.statemachine.order.sm.engine.OrderEvent.SHIP_ORDER;
import static com.thekuzea.sandbox.statemachine.order.sm.engine.OrderEvent.VALIDATE_ORDER;
import static com.thekuzea.sandbox.statemachine.order.sm.engine.OrderSmVariables.ORDER_CANCELLATION_REASON;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderStateMachineService orderStateMachineService;

    private final OrderRepository orderRepository;

    private final Supplier<Clock> clockSupplier;

    @Override
    @Transactional(readOnly = true)
    public List<OrderDto> getOrders(final int offset, final int limit) {
        final Pageable pageable = PageRequest.of(offset, limit);

        return orderRepository.findAll(pageable)
                .stream()
                .map(OrderMapper::mapToDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public OrderDto getOrderById(final String orderId) {
        final Optional<Order> foundOrder = orderRepository.findById(orderId);

        return foundOrder.map(OrderMapper::mapToDto)
                .orElseThrow(() -> new OrderNotFoundException("Order not found"));
    }

    @Override
    @Transactional
    public String createOrder(final OrderDto orderDto) {
        final Order order = OrderMapper.mapToEntity(orderDto);
        order.setOrderId(UUID.randomUUID().toString());
        order.setOrderState(OrderState.NEW);

        final Timestamp now = DateUtils.getTimestampWithClock(clockSupplier.get());
        order.setLastUpdatedUtcDateTime(now);

        orderRepository.save(order);
        orderStateMachineService.startStateMachine(order.getOrderId());

        return order.getOrderId();
    }

    @Override
    @Transactional
    public void cancelOrder(final OrderCancellationDto orderCancellationDto) {
        final String orderId = orderCancellationDto.getOrderId();
        checkStoredOrderStateMachineById(orderId);

        orderStateMachineService.addVariable(orderId, ORDER_CANCELLATION_REASON, orderCancellationDto.getReason());
        orderStateMachineService.sendEvent(orderId, CANCEL_ORDER);
    }

    @Override
    public void validateOrder(final String orderId) {
        checkStoredOrderStateMachineById(orderId);
        orderStateMachineService.sendEvent(orderId, VALIDATE_ORDER);
    }

    @Override
    public void requestPaymentForOrder(final String orderId) {
        checkStoredOrderStateMachineById(orderId);
        orderStateMachineService.sendEvent(orderId, REQUEST_PAYMENT);
    }

    @Override
    public void receivePaymentForOrder(final String orderId) {
        checkStoredOrderStateMachineById(orderId);
        orderStateMachineService.sendEvent(orderId, PAYMENT_RECEIVED);
    }

    @Override
    public void shipOrder(final String orderId) {
        checkStoredOrderStateMachineById(orderId);
        orderStateMachineService.sendEvent(orderId, SHIP_ORDER);
    }

    @Override
    public void deliverOrder(final String orderId) {
        checkStoredOrderStateMachineById(orderId);
        orderStateMachineService.sendEvent(orderId, DELIVER_ORDER);
    }

    private void checkStoredOrderStateMachineById(final String orderId) {
        final boolean existsStateMachine = orderStateMachineService.existsStateMachineByOrderId(orderId);

        if (!existsStateMachine) {
            final Optional<Order> foundOrder = orderRepository.findById(orderId);
            final Order order = foundOrder.orElseThrow(() -> new OrderNotFoundException("Order not found"));

            final OrderState orderState = order.getOrderState();
            orderStateMachineService.startStateMachineAtState(orderId, orderState);
        }
    }
}

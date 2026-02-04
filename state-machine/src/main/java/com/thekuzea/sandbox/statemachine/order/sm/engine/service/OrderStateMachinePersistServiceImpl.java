package com.thekuzea.sandbox.statemachine.order.sm.engine.service;

import java.sql.Timestamp;
import java.time.Clock;
import java.util.function.Supplier;

import lombok.RequiredArgsConstructor;
import org.springframework.statemachine.StateMachine;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.thekuzea.sandbox.statemachine.order.sm.engine.OrderEvent;
import com.thekuzea.sandbox.statemachine.order.persistence.model.Order;
import com.thekuzea.sandbox.statemachine.order.persistence.model.OrderState;
import com.thekuzea.sandbox.statemachine.order.persistence.OrderRepository;
import com.thekuzea.sandbox.statemachine.support.DateUtils;

@Service
@RequiredArgsConstructor
public class OrderStateMachinePersistServiceImpl implements OrderStateMachinePersistService {

    private final OrderRepository orderRepository;

    private final Supplier<Clock> clockSupplier;

    @Override
    @Transactional
    public void persist(final StateMachine<OrderState, OrderEvent> orderStateMachine) {
        final String orderId = orderStateMachine.getId();
        final OrderState orderState = orderStateMachine.getState().getId();

        orderRepository.findById(orderId).ifPresent((Order order) -> {
            final Timestamp now = DateUtils.getTimestampWithClock(clockSupplier.get());
            order.setLastUpdatedUtcDateTime(now);

            order.setOrderState(orderState);
            orderRepository.save(order);
        });
    }
}

package com.thekuzea.sandbox.statemachine.order.sm.engine.service;

import org.springframework.statemachine.StateMachine;

import com.thekuzea.sandbox.statemachine.order.sm.engine.OrderEvent;
import com.thekuzea.sandbox.statemachine.order.persistence.model.OrderState;

public interface OrderStateMachineCache {

    StateMachine<OrderState, OrderEvent> getStateMachineByOrderId(String orderId);

    void putStateMachine(StateMachine<OrderState, OrderEvent> stateMachine);
}

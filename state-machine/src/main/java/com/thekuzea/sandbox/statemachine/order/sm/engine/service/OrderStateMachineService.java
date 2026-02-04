package com.thekuzea.sandbox.statemachine.order.sm.engine.service;

import com.thekuzea.sandbox.statemachine.order.sm.engine.OrderEvent;
import com.thekuzea.sandbox.statemachine.order.persistence.model.OrderState;

public interface OrderStateMachineService {

    void startStateMachine(String orderId);

    void startStateMachineAtState(String orderId, OrderState state);

    void sendEvent(String orderId, OrderEvent event);

    boolean existsStateMachineByOrderId(String orderId);

    void addVariable(String orderId, String key, String value);
}

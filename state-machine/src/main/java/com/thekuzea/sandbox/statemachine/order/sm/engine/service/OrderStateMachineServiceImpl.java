package com.thekuzea.sandbox.statemachine.order.sm.engine.service;

import lombok.RequiredArgsConstructor;
import org.springframework.statemachine.StateMachine;
import org.springframework.statemachine.access.StateMachineAccess;
import org.springframework.statemachine.config.StateMachineFactory;
import org.springframework.statemachine.support.DefaultStateMachineContext;
import org.springframework.stereotype.Service;

import com.thekuzea.sandbox.statemachine.order.sm.engine.OrderEvent;
import com.thekuzea.sandbox.statemachine.order.sm.engine.OrderStateMachineInterceptor;
import com.thekuzea.sandbox.statemachine.order.persistence.model.OrderState;
import com.thekuzea.sandbox.statemachine.order.sm.engine.OrderStateMachineListener;

import static com.thekuzea.sandbox.statemachine.order.sm.engine.OrderSmVariables.ORDER_ID;

@Service
@RequiredArgsConstructor
public class OrderStateMachineServiceImpl implements OrderStateMachineService {

    private final StateMachineFactory<OrderState, OrderEvent> stateMachineFactory;

    private final OrderStateMachineListener orderStateMachineListener;

    private final OrderStateMachineInterceptor orderStateMachineInterceptor;

    private final OrderStateMachineCache orderStateMachineCache;

    @Override
    public void startStateMachine(final String orderId) {
        final StateMachine<OrderState, OrderEvent> stateMachine = prepareStateMachine(orderId);
        stateMachine.getExtendedState().getVariables().put(ORDER_ID, orderId);
        stateMachine.start();

        orderStateMachineCache.putStateMachine(stateMachine);
    }

    @Override
    public void startStateMachineAtState(final String orderId, final OrderState state) {
        final DefaultStateMachineContext<OrderState, OrderEvent> stateMachineContext = new DefaultStateMachineContext<>(state, null, null, null);
        final StateMachine<OrderState, OrderEvent> stateMachine = prepareStateMachine(orderId);

        stateMachine.getStateMachineAccessor()
                .doWithAllRegions((StateMachineAccess<OrderState, OrderEvent> accessor) -> accessor.resetStateMachine(stateMachineContext));

        stateMachine.start();

        orderStateMachineCache.putStateMachine(stateMachine);
    }

    @Override
    public void sendEvent(final String orderId, final OrderEvent event) {
        orderStateMachineCache.getStateMachineByOrderId(orderId).sendEvent(event);
    }

    @Override
    public boolean existsStateMachineByOrderId(final String orderId) {
        return orderStateMachineCache.getStateMachineByOrderId(orderId) != null;
    }

    @Override
    public void addVariable(final String orderId, final String key, final String value) {
        orderStateMachineCache.getStateMachineByOrderId(orderId)
                .getExtendedState()
                .getVariables()
                .put(key, value);
    }

    private StateMachine<OrderState, OrderEvent> prepareStateMachine(final String orderId) {
        final StateMachine<OrderState, OrderEvent> stateMachine = stateMachineFactory.getStateMachine(orderId);
        stateMachine.addStateListener(orderStateMachineListener);

        stateMachine.getStateMachineAccessor()
                .doWithAllRegions((StateMachineAccess<OrderState, OrderEvent> accessor) -> accessor.addStateMachineInterceptor(orderStateMachineInterceptor));

        return stateMachine;
    }
}

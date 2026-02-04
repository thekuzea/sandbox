package com.thekuzea.sandbox.statemachine.order.sm.engine;

import lombok.RequiredArgsConstructor;
import org.springframework.messaging.Message;
import org.springframework.statemachine.StateMachine;
import org.springframework.statemachine.state.State;
import org.springframework.statemachine.support.StateMachineInterceptorAdapter;
import org.springframework.statemachine.transition.Transition;
import org.springframework.stereotype.Component;

import com.thekuzea.sandbox.statemachine.order.sm.engine.service.OrderStateMachinePersistService;
import com.thekuzea.sandbox.statemachine.order.persistence.model.OrderState;

@Component
@RequiredArgsConstructor
public class OrderStateMachineInterceptor extends StateMachineInterceptorAdapter<OrderState, OrderEvent> {

    private final OrderStateMachinePersistService orderStateMachinePersistService;

    @Override
    public void postStateChange(final State<OrderState, OrderEvent> state,
                                final Message<OrderEvent> message,
                                final Transition<OrderState, OrderEvent> transition,
                                final StateMachine<OrderState, OrderEvent> stateMachine,
                                final StateMachine<OrderState, OrderEvent> rootStateMachine) {

        orderStateMachinePersistService.persist(stateMachine);
    }
}

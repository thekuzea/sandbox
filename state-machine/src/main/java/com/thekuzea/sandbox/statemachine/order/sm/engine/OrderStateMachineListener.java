package com.thekuzea.sandbox.statemachine.order.sm.engine;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.Message;
import org.springframework.statemachine.listener.StateMachineListenerAdapter;
import org.springframework.statemachine.state.State;
import org.springframework.stereotype.Component;

import com.thekuzea.sandbox.statemachine.order.persistence.model.OrderState;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderStateMachineListener extends StateMachineListenerAdapter<OrderState, OrderEvent> {

    @Override
    public void stateChanged(final State<OrderState, OrderEvent> from, final State<OrderState, OrderEvent> to) {
        log.info("Transitioned from {} to {}", from == null ? "none" : from.getId(), to.getId());
    }

    @Override
    public void eventNotAccepted(final Message<OrderEvent> event) {
        log.warn("Event {} was not accepted", event.getPayload());
    }
}

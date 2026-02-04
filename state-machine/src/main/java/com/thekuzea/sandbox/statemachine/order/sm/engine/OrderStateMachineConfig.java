package com.thekuzea.sandbox.statemachine.order.sm.engine;

import java.util.Map;
import java.util.Set;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.statemachine.StateContext;
import org.springframework.statemachine.config.EnableStateMachineFactory;
import org.springframework.statemachine.config.StateMachineConfigurerAdapter;
import org.springframework.statemachine.config.builders.StateMachineStateConfigurer;
import org.springframework.statemachine.config.builders.StateMachineTransitionConfigurer;

import com.thekuzea.sandbox.statemachine.order.persistence.model.OrderState;

import static com.thekuzea.sandbox.statemachine.order.sm.engine.OrderEvent.CANCEL_ORDER;
import static com.thekuzea.sandbox.statemachine.order.sm.engine.OrderEvent.DELIVER_ORDER;
import static com.thekuzea.sandbox.statemachine.order.sm.engine.OrderEvent.PAYMENT_RECEIVED;
import static com.thekuzea.sandbox.statemachine.order.sm.engine.OrderEvent.REQUEST_PAYMENT;
import static com.thekuzea.sandbox.statemachine.order.sm.engine.OrderEvent.SHIP_ORDER;
import static com.thekuzea.sandbox.statemachine.order.sm.engine.OrderEvent.VALIDATE_ORDER;
import static com.thekuzea.sandbox.statemachine.order.sm.engine.OrderEvent.VALIDATION_FAILED;
import static com.thekuzea.sandbox.statemachine.order.sm.engine.OrderSmVariables.ORDER_CANCELLATION_REASON;
import static com.thekuzea.sandbox.statemachine.order.sm.engine.OrderSmVariables.ORDER_ID;
import static com.thekuzea.sandbox.statemachine.order.persistence.model.OrderState.CANCELLED;
import static com.thekuzea.sandbox.statemachine.order.persistence.model.OrderState.DELIVERED;
import static com.thekuzea.sandbox.statemachine.order.persistence.model.OrderState.NEW;
import static com.thekuzea.sandbox.statemachine.order.persistence.model.OrderState.PAID;
import static com.thekuzea.sandbox.statemachine.order.persistence.model.OrderState.PAYMENT_PENDING;
import static com.thekuzea.sandbox.statemachine.order.persistence.model.OrderState.SHIPPED;
import static com.thekuzea.sandbox.statemachine.order.persistence.model.OrderState.VALIDATED;

@Slf4j
@Configuration
@EnableStateMachineFactory
public class OrderStateMachineConfig extends StateMachineConfigurerAdapter<OrderState, OrderEvent> {

    @Override
    public void configure(final StateMachineStateConfigurer<OrderState, OrderEvent> states) throws Exception {
        states
                .withStates()
                .initial(NEW)
                .end(DELIVERED)
                .states(Set.of(OrderState.values()));
    }

    @Override
    public void configure(final StateMachineTransitionConfigurer<OrderState, OrderEvent> transitions) throws Exception {
        transitions
                .withExternal()
                .source(NEW)
                .target(VALIDATED)
                .event(VALIDATE_ORDER)
                .and()
                .withExternal()
                .source(VALIDATED)
                .target(PAYMENT_PENDING)
                .event(REQUEST_PAYMENT)
                .and()
                .withExternal()
                .source(PAYMENT_PENDING)
                .target(PAID)
                .event(PAYMENT_RECEIVED)
                .action(OrderStateMachineConfig::paymentSuccessfulAction)
                .and()
                .withExternal()
                .source(PAID)
                .target(SHIPPED)
                .event(SHIP_ORDER)
                .and()
                .withExternal()
                .source(SHIPPED)
                .target(DELIVERED)
                .event(DELIVER_ORDER)
                .and()
                .withExternal()
                .source(NEW)
                .target(CANCELLED)
                .event(CANCEL_ORDER)
                .action(OrderStateMachineConfig::cancellationAction)
                .and()
                .withExternal()
                .source(VALIDATED)
                .target(CANCELLED)
                .event(CANCEL_ORDER)
                .action(OrderStateMachineConfig::cancellationAction)
                .and()
                .withExternal()
                .source(PAYMENT_PENDING)
                .target(CANCELLED)
                .event(CANCEL_ORDER)
                .action(OrderStateMachineConfig::cancellationAction)
                .and()
                .withExternal()
                .source(VALIDATED)
                .target(CANCELLED)
                .event(VALIDATION_FAILED)
                .action(OrderStateMachineConfig::cancellationAction);
    }

    private static void paymentSuccessfulAction(StateContext<OrderState, OrderEvent> ctx) {
        final Map<Object, Object> variables = ctx.getExtendedState().getVariables();
        log.info("Payment successful for order: {}", variables.get(ORDER_ID));
    }

    private static void cancellationAction(final StateContext<OrderState, OrderEvent> ctx) {
        final Map<Object, Object> variables = ctx.getExtendedState().getVariables();
        log.info("Payment was canceled for order: {} with reason: {}", variables.get(ORDER_ID), variables.get(ORDER_CANCELLATION_REASON));
    }
}

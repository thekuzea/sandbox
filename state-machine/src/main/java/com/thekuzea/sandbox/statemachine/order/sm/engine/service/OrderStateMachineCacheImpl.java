package com.thekuzea.sandbox.statemachine.order.sm.engine.service;

import java.util.concurrent.TimeUnit;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.RemovalCause;
import com.google.common.cache.RemovalNotification;
import lombok.extern.slf4j.Slf4j;
import org.springframework.statemachine.StateMachine;
import org.springframework.stereotype.Service;

import com.thekuzea.sandbox.statemachine.order.sm.engine.OrderEvent;
import com.thekuzea.sandbox.statemachine.order.sm.engine.OrderStateMachineProperties;
import com.thekuzea.sandbox.statemachine.order.persistence.model.OrderState;

@Slf4j
@Service
public class OrderStateMachineCacheImpl implements OrderStateMachineCache {

    private final Cache<String, StateMachine<OrderState, OrderEvent>> cache;

    public OrderStateMachineCacheImpl(final OrderStateMachineProperties properties) {
        this.cache = CacheBuilder.newBuilder()
                .maximumSize(properties.getMaximumCacheSize())
                .expireAfterWrite(properties.getRecordTtlMinutes(), TimeUnit.MINUTES)
                .removalListener((RemovalNotification<String, StateMachine<OrderState, OrderEvent>> notification) -> {
                    if (notification.getCause() == RemovalCause.EXPIRED) {
                        log.debug("State machine with ID: {} is expired in cache", notification.getKey());
                        notification.getValue().stop();
                    }
                })
                .build();
    }

    public StateMachine<OrderState, OrderEvent> getStateMachineByOrderId(final String orderId) {
        return cache.getIfPresent(orderId);
    }

    public void putStateMachine(final StateMachine<OrderState, OrderEvent> stateMachine) {
        cache.put(stateMachine.getId(), stateMachine);
    }
}

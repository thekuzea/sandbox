package com.thekuzea.sandbox.statemachine.order.sm.engine;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Setter
@Getter
@Component
@ConfigurationProperties(prefix = "order-app.state-machine-cache")
public class OrderStateMachineProperties {

    private static final int DEFAULT_MAXIMUM_CACHE_SIZE = 1000;

    private static final int DEFAULT_RECORD_TTL_MINUTES = 5;

    private int maximumCacheSize = DEFAULT_MAXIMUM_CACHE_SIZE;

    private int recordTtlMinutes = DEFAULT_RECORD_TTL_MINUTES;
}

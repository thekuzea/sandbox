package com.thekuzea.sandbox.statemachine.order.persistence.model;

public enum OrderState {
    NEW,
    VALIDATED,
    PAYMENT_PENDING,
    PAID,
    SHIPPED,
    DELIVERED,
    CANCELLED
}

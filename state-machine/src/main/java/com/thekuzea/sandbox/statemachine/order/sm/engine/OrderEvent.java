package com.thekuzea.sandbox.statemachine.order.sm.engine;

public enum OrderEvent {
    VALIDATE_ORDER,
    VALIDATION_FAILED,
    REQUEST_PAYMENT,
    PAYMENT_RECEIVED,
    SHIP_ORDER,
    DELIVER_ORDER,
    CANCEL_ORDER
}

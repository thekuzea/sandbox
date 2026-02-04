package com.thekuzea.sandbox.statemachine.order.exception;

public class OrderNotFoundException extends RuntimeException {

    public OrderNotFoundException(final String message) {
        super(message);
    }
}

package com.thekuzea.sandbox.java17.order;

class OrderService {

  public String getStatusDescription(final OrderStatus status) {
    return switch (status) {
      case NEW: yield "New order";
      case PAID: yield "Order was paid";
      case SHIPPED: yield "Order was shipped for departure";
      case DELIVERED: yield "Order was delivered to the described destination";
      case CANCELLED: yield "Order was cancelled";
    };
  }

  public boolean canBeCancelled(final OrderStatus status) {
    return switch(status) {
      case NEW, PAID -> {
        yield true;
      }
      case SHIPPED, DELIVERED -> {
        yield false;
      }
      case CANCELLED -> {
        throw new IllegalArgumentException("Order is already cancelled");
      }
    };
  }
}

package com.thekuzea.sandbox.java17.order;

public class OrderSandbox {

  public static void main(String[] args) {
    final OrderService orderService = new OrderService();

    System.out.println(orderService.getStatusDescription(OrderStatus.PAID));
    System.out.println(orderService.canBeCancelled(OrderStatus.NEW));
    System.out.println(orderService.canBeCancelled(OrderStatus.SHIPPED));
  }
}

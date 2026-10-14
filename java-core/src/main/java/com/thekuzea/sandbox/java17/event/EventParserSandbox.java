package com.thekuzea.sandbox.java17.event;

import java.math.BigDecimal;

public class EventParserSandbox {

  public static void main(String[] args) {
    final EventParseService eventParseService = new EventParseService();

    final UserCreatedEvent userCreatedEvent = new UserCreatedEvent("alex");
    final UserBlockedEvent userBlockedEvent = new UserBlockedEvent("john", "suspicious activity");
    final PaymentCompletedEvent paymentCompletedEvent = new PaymentCompletedEvent(new BigDecimal(150));

    System.out.println(eventParseService.describe(userCreatedEvent));
    System.out.println(eventParseService.describe(userBlockedEvent));
    System.out.println(eventParseService.describe(paymentCompletedEvent));
  }
}

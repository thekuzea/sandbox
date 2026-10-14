package com.thekuzea.sandbox.java17.event;

import static java.lang.String.format;

class EventParseService {

  public String describeJava8(final Object event) {
    if (event instanceof UserCreatedEvent) {
      return "User created: " + ((UserCreatedEvent) event).username();
    } else if (event instanceof UserBlockedEvent) {
      return format("User blocked: %s, %s", ((UserBlockedEvent) event).username(), ((UserBlockedEvent) event).reason());
    } else if (event instanceof PaymentCompletedEvent) {
      return "Payment completed: " + ((PaymentCompletedEvent) event).amount();
    }

    return null;
  }

  public String describe(final Object event) {
    return switch (event) {
      case UserCreatedEvent userCreatedEvent -> "User created: " + userCreatedEvent.username();

      case UserBlockedEvent userBlockedEvent ->
        format("User blocked: %s, %s", userBlockedEvent.username(), userBlockedEvent.reason());

      case PaymentCompletedEvent paymentCompletedEvent -> "Payment completed: " + paymentCompletedEvent.amount();

      default -> null;
    };
  }
}

package com.thekuzea.sandbox.java17.payment;

import java.math.BigDecimal;

final class CardPayment extends Payment {

  private static final BigDecimal FEE_PERCENT = BigDecimal.TWO;

  public CardPayment(final long amount) {
    super(amount);
  }

  @Override
  public BigDecimal calculateFee() {
    return amount.divide(ONE_HUNDRED)
      .multiply(ONE_HUNDRED.add(FEE_PERCENT))
      .subtract(amount);
  }
}

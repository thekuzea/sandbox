package com.thekuzea.sandbox.java17.payment;

import java.math.BigDecimal;

non-sealed class BankTransfer extends Payment {

  private static final BigDecimal FIXED_FEE_AMOUNT = new BigDecimal(50);

  public BankTransfer(final long amount) {
    super(amount);
  }

  @Override
  public BigDecimal calculateFee() {
    return FIXED_FEE_AMOUNT;
  }
}

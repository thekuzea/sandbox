package com.thekuzea.sandbox.java17.payment;

import java.math.BigDecimal;

sealed abstract class Payment permits BankTransfer, CardPayment, CryptoPayment {

  protected static final BigDecimal ONE_HUNDRED = new BigDecimal(100);

  protected final BigDecimal amount;

  public Payment(final long amount) {
    this.amount = new BigDecimal(amount);
  }

  public BigDecimal getAmount() {
    return amount;
  }

  public abstract BigDecimal calculateFee();
}

package com.thekuzea.sandbox.java8.txn;

import java.math.BigDecimal;

class Transaction {

  private final String account;

  private final String type;

  private final BigDecimal amount;

  public Transaction(final String account, final String type, final BigDecimal amount) {
    this.account = account;
    this.type = type;
    this.amount = amount;
  }

  public String getAccount() {
    return account;
  }

  public String getType() {
    return type;
  }

  public BigDecimal getAmount() {
    return amount;
  }

  @Override
  public String toString() {
    return "Transaction{" +
      "account='" + account + '\'' +
      ", type='" + type + '\'' +
      ", amount=" + amount +
      '}';
  }
}

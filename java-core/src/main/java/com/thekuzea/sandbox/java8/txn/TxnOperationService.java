package com.thekuzea.sandbox.java8.txn;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

class TxnOperationService {

  public List<Transaction> findDepositTransactions(final List<Transaction> transactions) {
    return transactions.stream()
      .filter(transaction -> transaction.getType().equals("DEPOSIT"))
      .toList();
  }

  public BigDecimal calculateSumOfTransactions(final List<Transaction> transactions) {
    return transactions.stream()
      .map(Transaction::getAmount)
      .reduce(BigDecimal.ZERO, BigDecimal::add);
  }

  public BigDecimal findMaxAmountTransaction(final List<Transaction> transactions) {
    return transactions.stream()
      .max(Comparator.comparing(Transaction::getAmount))
      .map(Transaction::getAmount)
      .orElseThrow(NoSuchElementException::new);
  }

  public Map<String, List<Transaction>> getTransactionsGroupByAccount(final List<Transaction> transactions) {
    return transactions.stream()
      .collect(Collectors.groupingBy(Transaction::getAccount, Collectors.toList()));
  }

  public Map<String, BigDecimal> getAccountBalance(final List<Transaction> transactions) {
    return transactions.stream()
      .collect(Collectors.toMap(Transaction::getAccount,
        (transaction) -> {
          if (transaction.getType().equals("DEPOSIT")) {
            return transaction.getAmount();
          } else {
            return transaction.getAmount().negate();
          }
        },
        BigDecimal::add));
  }
}

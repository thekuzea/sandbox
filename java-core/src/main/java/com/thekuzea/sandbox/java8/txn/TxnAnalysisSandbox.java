package com.thekuzea.sandbox.java8.txn;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class TxnAnalysisSandbox {

  public static void main(String[] args) {
    final List<Transaction> transactions = createTransactions();
    final TxnOperationService txnOperationService = new TxnOperationService();

    System.out.println("Deposit transactions:");
    txnOperationService.findDepositTransactions(transactions).forEach(System.out::println);

    final BigDecimal sumOfTransactions = txnOperationService.calculateSumOfTransactions(transactions);
    System.out.println("\nSum of transactions: " + sumOfTransactions);

    final BigDecimal maxAmountTransaction = txnOperationService.findMaxAmountTransaction(transactions);
    System.out.println("\nMax amount transaction: " + maxAmountTransaction);

    final Map<String, List<Transaction>> txnGroupByAccount = txnOperationService.getTransactionsGroupByAccount(transactions);
    System.out.println("\nTransactions grouped by Account: ");
    txnGroupByAccount.forEach((account, txnList) -> txnList.forEach(System.out::println));

    final Map<String, BigDecimal> accountBalance = txnOperationService.getAccountBalance(transactions);
    System.out.println("\nAccount balances: ");
    accountBalance.forEach((account, amount) -> System.out.println(account + ": " + amount));
  }

  private static List<Transaction> createTransactions() {
    return List.of(
      new Transaction("A-100", "DEPOSIT", BigDecimal.valueOf(100)),
      new Transaction("A-100", "WITHDRAWAL", BigDecimal.valueOf(30)),
      new Transaction("A-200", "DEPOSIT", BigDecimal.valueOf(250)),
      new Transaction("A-100", "DEPOSIT", BigDecimal.valueOf(50)),
      new Transaction("A-200", "WITHDRAWAL", BigDecimal.valueOf(80))
    );
  }
}

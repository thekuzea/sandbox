package com.thekuzea.sandbox.java17.payment;

public class PaymentSandbox {

  public static void main(String[] args) {
    final Payment cardPayment = new CardPayment(320);
    final Payment cryptoPayment = new CryptoPayment(720);
    final Payment bankTransfer = new BankTransfer(350);

    System.out.printf("Card payment fee for amount: %s, is: %s", cardPayment.getAmount(), cardPayment.calculateFee());
    System.out.printf("\nCrypto payment fee for amount: %s, is: %s", cryptoPayment.getAmount(), cryptoPayment.calculateFee());
    System.out.printf("\nBank transfer fee for amount: %s, is: %s", bankTransfer.getAmount(), bankTransfer.calculateFee());
  }
}

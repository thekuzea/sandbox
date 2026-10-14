package com.thekuzea.sandbox.java17.dto;

final class ValidationService {

  private ValidationService() {
  }

  public static void validate(final String fieldName, final String fieldValue, final String errorMessage) {
    if (fieldValue == null || fieldValue.isBlank()) {
      throw new IllegalArgumentException(String.join(" ", fieldName, errorMessage));
    }
  }

  public static void validate(final String fieldName, final long fieldValue) {
    if (fieldValue <= 0) {
      throw new IllegalArgumentException(String.join(" ", fieldName, "must be positive"));
    }
  }
}

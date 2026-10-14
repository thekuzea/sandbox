package com.thekuzea.sandbox.java17.dto;

import java.util.function.Supplier;

public class RecordValidationSandbox {

  public static void main(String[] args) {
    testValidation(
      () -> new UserDto(1, "admin", new UserDto.AddressDto("", "Marconi House, Digges Lane")),
      "city must not be blank"
    );

    testValidation(
      () -> new UserDto(1, "admin", new UserDto.AddressDto("Dublin", "")),
      "street must not be blank"
    );

    testValidation(
      () -> new UserDto(0, "admin", new UserDto.AddressDto("Dublin", "Marconi House, Digges Lane")),
      "id must be positive"
    );

    testValidation(
      () -> new UserDto(1, "", new UserDto.AddressDto("Dublin", "Marconi House, Digges Lane")),
      "name must not be blank"
    );
  }

  private static void testValidation(final Supplier<UserDto> userSupplier, final String expectedMessage) {
    try {
      userSupplier.get();
    } catch (IllegalArgumentException e) {
      if (!expectedMessage.equals(e.getMessage())) {
        throw new RuntimeException(String.format("Expected: [%s], but actual: [%s]", expectedMessage, e.getMessage()));
      }
    }
  }
}

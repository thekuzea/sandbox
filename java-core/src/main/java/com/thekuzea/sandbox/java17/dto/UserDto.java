package com.thekuzea.sandbox.java17.dto;

record UserDto(long id, String name, AddressDto address) {

  public UserDto {
    ValidationService.validate("id", id);
    ValidationService.validate("name", name, "must not be blank");
  }

  record AddressDto(String city, String street) {

    public AddressDto {
      ValidationService.validate("city", city, "must not be blank");
      ValidationService.validate("street", street, "must not be blank");
    }
  }
}

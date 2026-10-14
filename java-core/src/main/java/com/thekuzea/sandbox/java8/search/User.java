package com.thekuzea.sandbox.java8.search;

class User {

  private final Long id;

  private final String name;

  private final int age;

  private final String city;

  public User(final Long id, final String name, final int age, final String city) {
    this.id = id;
    this.name = name;
    this.age = age;
    this.city = city;
  }

  public Long getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public int getAge() {
    return age;
  }

  public String getCity() {
    return city;
  }

  @Override
  public String toString() {
    return "User{" +
      "id=" + id +
      ", name='" + name + '\'' +
      ", age=" + age +
      ", city='" + city + '\'' +
      '}';
  }
}

package com.thekuzea.sandbox.java8.search;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class UserSearchService {

  public List<User> findUsersOlderThan(final List<User> users, final int age) {
    return users.stream()
      .filter(user -> user.getAge() > age)
      .toList();
  }

  public List<User> getUsersSortedByAgeAndName(final List<User> users) {
    return users.stream()
      .sorted(
        Comparator.comparing(User::getAge)
          .thenComparing(User::getName)
      )
      .toList();
  }

  public List<String> getListOfDistinctUserCities(final List<User> users) {
    return users.stream()
      .map(User::getCity)
      .distinct()
      .toList();
  }

  public Map<String, Integer> getYoungestAgePerCity(final List<User> users) {
    return users.stream()
      .collect(Collectors.groupingBy(
        User::getCity,
        Collectors.collectingAndThen(
          Collectors.minBy(Comparator.comparingInt(User::getAge)),
          result -> result.map(User::getAge).orElseThrow()
        )
      ));
  }

  public Map<String, List<User>> getUsersGroupedByCity(final List<User> users) {
    return users.stream()
      .collect(Collectors.groupingBy(User::getCity, Collectors.toList()));
  }
}

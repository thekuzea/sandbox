package com.thekuzea.sandbox.java8.search;

import java.util.List;
import java.util.Map;

public class UserSearchSandbox {

  public static void main(String[] args) {
    final List<User> users = createUsers();
    final UserSearchService userSearchService = new UserSearchService();

    final int searchAge = 25;
    final List<User> usersOlderThanCriteria = userSearchService.findUsersOlderThan(users, searchAge);
    System.out.println("Users older than " + searchAge + ": ");
    usersOlderThanCriteria.forEach(System.out::println);

    final List<User> usersSortedByAgeAndName = userSearchService.getUsersSortedByAgeAndName(users);
    System.out.println("\nUsers sorted by age and name: ");
    usersSortedByAgeAndName.forEach(System.out::println);

    final List<String> distinctUserCities = userSearchService.getListOfDistinctUserCities(users);
    System.out.println("\nDistinct user cities: ");
    distinctUserCities.forEach(System.out::println);

    final Map<String, Integer> youngestAgePerCity = userSearchService.getYoungestAgePerCity(users);
    System.out.println("\nYoungest age per city: ");
    youngestAgePerCity.forEach((city, age) -> System.out.println(city + ": " + age));

    final Map<String, List<User>> usersGroupedByCity = userSearchService.getUsersGroupedByCity(users);
    System.out.println("\nUsers grouped by city: ");
    usersGroupedByCity.forEach((city, userList) -> userList.forEach(System.out::println));
  }

  private static List<User> createUsers() {
    return List.of(
      new User(1L, "John Doe", 20, "New York"),
      new User(2L, "Mark Churchill", 32, "New York"),
      new User(3L, "Chadwick Burke", 19,"Victoria"),
      new User(4L, "Gretchen Burch", 32,"Bursa"),
      new User(5L, "Talon Goodman", 46,"Bursa"),
      new User(6L, "Salvador Carter", 15,"Victoria"),
      new User(7L, "Laura Walls", 48,"North Gyeongsang"),
      new User(8L, "Tom Trump", 51,"Dublin")
    );
  }
}

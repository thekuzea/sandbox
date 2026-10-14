package com.thekuzea.sandbox.java17.map;

import java.util.HashMap;
import java.util.Map;

public class RecordHashMapSandbox {

  public static void main(String[] args) {
    final Map<UserDto, String> map = new HashMap<>();

    final UserDto user1 = new UserDto(1, "User1");
    final UserDto user2 = new UserDto(1, "User1");

    map.put(user1, "John");
    map.put(user2, "Doe");

    System.out.println(user1 == user2);
    System.out.println(user1.equals(user2));

    System.out.println();
    System.out.println(user1.hashCode());
    System.out.println(user2.hashCode());
    System.out.println(user1.hashCode() == user2.hashCode());

    System.out.println();
    System.out.println(map.get(user1));
    System.out.println(map.get(user2));

    System.out.println();
    System.out.println(user1);
  }
}

package com.lakshay.graphql;

import java.util.Arrays;
import java.util.List;

public record Book(
    Integer id,
    String name,
    Integer pageCount,
    Integer authorId
) {
  public static List<Book> books  = Arrays.asList(
      new Book(1, "Naruto", 604, 1),
      new Book(2, "One Piece", 904, 2),
      new Book(3, "Dragon Ball", 704, 3),
      new Book(4, "Bleach", 606, 4),
      new Book(5, "Beserk", 104, 5)
  );

  public static Book getBookById(Integer id) {
    return books.stream()
        .filter(b -> b.id.equals(id))
        .findFirst()
        .orElse(null);
  }
}

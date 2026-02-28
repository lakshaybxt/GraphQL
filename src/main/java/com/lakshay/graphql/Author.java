package com.lakshay.graphql;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public record Author(
    Integer id,
    String name
) {
  public static List<Author> authors = Arrays.asList(
      new Author(1, "Masashi Kishimoto"),
      new Author(2, "Eiichiro Oda"),
      new Author(3, "Akira Toriyama"),
      new Author(4, "Tite Kubo"),
      new Author(5, "Kentaro Miura")
  );

  public static Optional<Author> getAuthorById(Integer id) {
    return authors.stream()
        .filter(b-> b.id.equals(id))
        .findFirst();
  }
}

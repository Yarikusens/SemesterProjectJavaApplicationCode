package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GenreTest
{
  @Test void fromLabelTest()
  {
    assertThrows(IllegalArgumentException.class, () -> Genre.fromLabel("Non-existing genre"));
    assertThrows(IllegalArgumentException.class, () -> Genre.fromLabel(" "));
    assertThrows(IllegalArgumentException.class, () -> Genre.fromLabel(""));
    assertThrows(IllegalArgumentException.class, () -> Genre.fromLabel(null));

    assertDoesNotThrow(() -> Genre.fromLabel("Comedy"));
  }
}
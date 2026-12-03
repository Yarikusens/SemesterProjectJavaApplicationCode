package model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ContentUnitListTest
{
  @Test void setTitleTest()
  {
    ContentUnit unit1 = new Book("Atomic Habitz");
    assertDoesNotThrow(() -> unit1.setTitle("Atomic Habits"));
    assertEquals("Atomic Habits", unit1.getTitle());
    assertThrows(IllegalArgumentException.class, () -> unit1.setTitle(null));
    assertThrows(IllegalArgumentException.class, () -> unit1.setTitle(""));
    assertThrows(IllegalArgumentException.class, () -> unit1.setTitle(" "));
  }

  @Test void setAuthorTest()
  {
    ContentUnit unit1 = new Book("Atomic Habits");
    assertDoesNotThrow(() -> unit1.setAuthor("James Clear"));
    assertEquals("James Clear", unit1.getAuthor());
    assertDoesNotThrow(() -> unit1.setAuthor(null));
    assertEquals("No author added", unit1.getAuthor());
    assertDoesNotThrow(() -> unit1.setAuthor(""));
    assertEquals("No author added", unit1.getAuthor());
    assertDoesNotThrow(() -> unit1.setAuthor(" "));
    assertEquals("No author added", unit1.getAuthor());
  }

  @Test void setGenresTest()
  {
    ContentUnit unit1 = new Book("Atomic Habits");
    assertDoesNotThrow(() -> unit1.setGenres(new ArrayList<Genre>(List.of(Genre.SELF_HELP, Genre.NON_FICTION))));
    assertEquals(new ArrayList<Genre>(List.of(Genre.SELF_HELP, Genre.NON_FICTION)), unit1.getGenres());
    assertDoesNotThrow(() -> unit1.setGenres(null));
    assertEquals(new ArrayList<Genre>(), unit1.getGenres());
    assertDoesNotThrow(() -> unit1.setGenres(new ArrayList<Genre>()));
    assertEquals(new ArrayList<Genre>(), unit1.getGenres());
  }

  @Test void ratingsTest()
  {
    ContentUnit unit1 = new Book("Atomic Habits");
    assertEquals(0, unit1.getAverageRating());

    assertThrows(IllegalArgumentException.class, () -> unit1.addRating(0));
    assertThrows(IllegalArgumentException.class, () -> unit1.addRating(11));

    assertDoesNotThrow(() -> unit1.addRating(1));
    assertDoesNotThrow(() -> unit1.addRating(10));
    assertEquals(5.5, unit1.getAverageRating());

    assertDoesNotThrow(() -> unit1.addRating(10));
    assertEquals(7, unit1.getAverageRating());

    assertDoesNotThrow(() -> unit1.removeRating(10));
    assertEquals(5.5, unit1.getAverageRating());
    assertDoesNotThrow(() -> unit1.removeRating(1));
    assertEquals(10, unit1.getAverageRating());
  }

  @Test void getAverageRatingToStringTest()
  {
    ContentUnit unit1 = new Book("Atomic Habits");
    assertEquals("Not rated yet", unit1.getAverageRatingToString());
    unit1.addRating(1);
    unit1.addRating(10);
    assertEquals("5.5", unit1.getAverageRatingToString());
  }

  @Test void toStringTest()
  {
    ContentUnit unit1 = new Book("Atomic Habits", "James Clear", new Date(16, 10, 2018),
        new ArrayList<Genre>(List.of(Genre.SELF_HELP, Genre.NON_FICTION)), 320);

    assertEquals("Atomic Habits", unit1.getTitle());
    assertEquals("James Clear", unit1.getAuthor());
    assertEquals("16.10.2018", unit1.getProductionDateToString());
    assertEquals("\n - Self-help\n" + " - Non-fiction", unit1.getGenresToString());
    assertEquals("Book", unit1.getType());
    assertEquals(0, unit1.getAverageRating());

    unit1 = new Book("Atomic Habits");
    assertEquals("Atomic Habits", unit1.getTitle());
    assertEquals("No author added", unit1.getAuthor());
    assertEquals("No production date is added", unit1.getProductionDateToString());
    assertEquals("No genres added", unit1.getGenresToString());
    assertEquals("Book", unit1.getType());
    assertEquals(0, unit1.getAverageRating());
  }
}
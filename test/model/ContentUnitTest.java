package model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ContentUnitTest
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
    assertEquals("Unknown", unit1.getAuthor());
    assertDoesNotThrow(() -> unit1.setAuthor(""));
    assertEquals("Unknown", unit1.getAuthor());
    assertDoesNotThrow(() -> unit1.setAuthor(" "));
    assertEquals("Unknown", unit1.getAuthor());
  }

  @Test void setGenresTest()
  {
    ContentUnit unit1 = new Book("Atomic Habits");
    assertDoesNotThrow(() -> unit1.setGenres(new ArrayList<Genre>(
        List.of(Genre.SELF_HELP, Genre.NON_FICTION))));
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
    assertEquals("Self-help, Non-fiction", unit1.getGenresToString());
    assertEquals("Book", unit1.getType());
    assertEquals(0, unit1.getAverageRating());

    unit1 = new Book("Atomic Habits");
    assertEquals("Atomic Habits", unit1.getTitle());
    assertEquals("Unknown", unit1.getAuthor());
    assertEquals("Unknown", unit1.getProductionDateToString());
    assertEquals("Unknown", unit1.getGenresToString());
    assertEquals("Book", unit1.getType());
    assertEquals(0, unit1.getAverageRating());
  }

  @Test void equalsTest()
  {
    ContentUnit unit = new Book("Atomic Habits", "James Clear", new Date(16, 10, 2018),
        new ArrayList<Genre>(List.of(Genre.SELF_HELP, Genre.NON_FICTION)), 320);

    ContentUnit unitEqual = new Book("Atomic Habits", "James Clear", new Date(16, 10, 2018),
        new ArrayList<Genre>(List.of(Genre.SELF_HELP, Genre.NON_FICTION)), 320);

    ContentUnit unitOtherTitle = new Book("Nuclear Rabbits", "James Clear", new Date(16, 10, 2018),
        new ArrayList<Genre>(List.of(Genre.SELF_HELP, Genre.NON_FICTION)), 320);

    ContentUnit unitOtherAuthor = new Book("Atomic Habits", "Habib Nurmagomedov", new Date(16, 10, 2018),
        new ArrayList<Genre>(List.of(Genre.SELF_HELP, Genre.NON_FICTION)), 320);

    ContentUnit unitOtherDate = new Book("Atomic Habits", "James Clear", new Date(1, 1, 2000),
        new ArrayList<Genre>(List.of(Genre.SELF_HELP, Genre.NON_FICTION)), 320);

    ContentUnit unitOtherGenres = new Book("Atomic Habits", "James Clear", new Date(16, 10, 2018),
        new ArrayList<Genre>(List.of(Genre.FANTASY, Genre.ADVENTURE, Genre.CRIME)), 320);

    assertTrue(unit.equals(unitEqual));
    assertFalse(unit.equals(unitOtherTitle));
    assertFalse(unit.equals(unitOtherAuthor));
    assertFalse(unit.equals(unitOtherDate));
    assertFalse(unit.equals(unitOtherGenres));
    assertFalse(unit.equals(null));
  }
}
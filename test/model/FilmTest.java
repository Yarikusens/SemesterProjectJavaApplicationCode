package model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FilmTest
{
  @Test void nonNullLengthTest() {
    Film film1 = new Film("Martian", "Ridley Scott", new Date(2, 10, 2015),
        new ArrayList<Genre>(List.of(Genre.SCI_FI, Genre.ADVENTURE, Genre.DRAMA)),
        new Time(2, 21, 38));
    assertEquals(8498, film1.getLength().getTotalSeconds());
    assertDoesNotThrow(() -> film1.setLength(null));
    assertEquals(null, film1.getLength());
  }

  @Test void getNumberOfSeasonsToStringTest()
  {
    Film film1 = new Film("Martian", "Ridley Scott", new Date(2, 10, 2015),
        new ArrayList<Genre>(List.of(Genre.SCI_FI, Genre.ADVENTURE, Genre.DRAMA)),
        new Time(2, 21, 38));
    assertEquals("02:21:38", film1.getLengthToString());
    assertDoesNotThrow(() -> film1.setLength(new Time(2, 21, 0)));
    assertEquals("02:21", film1.getLengthToString());
    assertDoesNotThrow(() -> film1.setLength(null));
    assertEquals("Unknown", film1.getLengthToString());
  }

  @Test void toStringTest(){
    Film film1 = new Film("Martian", "Ridley Scott", new Date(2, 10, 2015),
        new ArrayList<Genre>(List.of(Genre.SCI_FI, Genre.ADVENTURE, Genre.DRAMA)),
        new Time(2, 21, 0));
    assertEquals("Title: Martian\n" + "Author: Ridley Scott\n"
        + "Production Date: 02.10.2015\n" + "Genres: Sci-fi, Adventure, Drama\n"
        + "Average rating: Not rated yet\n" + "Type: Film\n"
        + "Length: 02:21", film1.toString());

    film1 = new Film("Martian");
    assertEquals("Title: Martian\n" + "Author: Unknown\n"
        + "Production Date: Unknown\n" + "Genres: Unknown\n"
        + "Average rating: Not rated yet\n" + "Type: Film\n"
        + "Length: Unknown", film1.toString());
  }

  @Test void editTest()
  {
    Film film1 = new Film("Arrival");
    film1.addRating(1);
    film1.addRating(10);
    assertEquals(5.5, film1.getAverageRating());

    Film film2 = new Film("Martian", "Ridley Scott", new Date(2, 10, 2015),
        new ArrayList<Genre>(List.of(Genre.SCI_FI, Genre.ADVENTURE, Genre.DRAMA)),
        new Time(2, 21, 38));

    assertThrows(IllegalArgumentException.class, () -> film1.edit(null));

    assertDoesNotThrow(() -> film1.edit(film2));
    assertEquals("Martian", film1.getTitle());
    assertEquals("Ridley Scott", film1.getAuthor());
    assertEquals("02.10.2015", film1.getProductionDateToString());
    assertEquals("Sci-fi, Adventure, Drama", film1.getGenresToString());
    assertEquals("02:21:38", film1.getLengthToString());
    assertEquals(5.5, film1.getAverageRating());
  }

  @Test void equalsTest()
  {
    Film film = new Film("Martian", "Ridley Scott", new Date(2, 10, 2015),
      new ArrayList<Genre>(List.of(Genre.SCI_FI, Genre.ADVENTURE, Genre.DRAMA)),
      new Time(2, 21, 38));

    Film filmEqual = new Film("Martian", "Ridley Scott", new Date(2, 10, 2015),
        new ArrayList<Genre>(List.of(Genre.SCI_FI, Genre.ADVENTURE, Genre.DRAMA)),
        new Time(2, 21, 38));

    Film filmOtherLength = new Film("Martian", "Ridley Scott", new Date(2, 10, 2015),
        new ArrayList<Genre>(List.of(Genre.SCI_FI, Genre.ADVENTURE, Genre.DRAMA)),
        new Time(1, 0, 0));

    assertTrue(film.equals(film));
    assertTrue(film.equals(filmEqual));
    assertFalse(film.equals(filmOtherLength));
    assertFalse(film.equals(null));
  }
}
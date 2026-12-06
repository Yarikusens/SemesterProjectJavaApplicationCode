package model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MusicalTest
{
  @Test void nonNullLengthTest() {
    Musical musical1 = new Musical("Lion King", "Roger Allers and Rob Minkoff", new Date(24, 6, 1994),
        new ArrayList<Genre>(List.of(Genre.ADVENTURE, Genre.DRAMA)),
        new Time(1, 28, 24), "Circle of Life");
    assertEquals(5304, musical1.getLength().getTotalSeconds());
    assertDoesNotThrow(() -> musical1.setLength(null));
    assertEquals(null, musical1.getLength());
  }

  @Test void nonNullBestSongTest() {
    Musical musical1 = new Musical("Lion King", "Roger Allers and Rob Minkoff", new Date(24, 6, 1994),
        new ArrayList<Genre>(List.of(Genre.ADVENTURE, Genre.DRAMA)),
        new Time(1, 28, 24), "Circle of Life");
    assertEquals("Circle of Life", musical1.getBestSongTitle());
    assertDoesNotThrow(() -> musical1.setBestSongTitle(null));
    assertEquals("Unknown", musical1.getBestSongTitle());
  }

  @Test void getNumberOfSeasonsToStringTest()
  {
    Musical musical1 = new Musical("Lion King", "Roger Allers and Rob Minkoff", new Date(24, 6, 1994),
        new ArrayList<Genre>(List.of(Genre.ADVENTURE, Genre.DRAMA)),
        new Time(1, 28, 24), "Circle of Life");
    assertEquals("01:28:24", musical1.getLengthToString());
    assertDoesNotThrow(() -> musical1.setLength(new Time(1, 28, 0)));
    assertEquals("01:28", musical1.getLengthToString());
    assertDoesNotThrow(() -> musical1.setLength(null));
    assertEquals("Unknown", musical1.getLengthToString());
  }

  @Test void toStringTest(){
    Musical musical1 = new Musical("Lion King", "Roger Allers and Rob Minkoff", new Date(24, 6, 1994),
        new ArrayList<Genre>(List.of(Genre.ADVENTURE, Genre.DRAMA)),
        new Time(1, 28, 24), "Circle of Life");
    assertEquals("Title: Lion King\n" + "Author: Roger Allers and Rob Minkoff\n"
        + "Production Date: 24.06.1994\n" + "Genres: Adventure, Drama\n"
        + "Average rating: Not rated yet\n" + "Type: Musical\n"
        + "Length: 01:28:24\n"+ "Best song title: Circle of Life", musical1.toString());

    musical1 = new Musical("Lion King");
    assertEquals("Title: Lion King\n" + "Author: Unknown\n"
        + "Production Date: Unknown\n" + "Genres: Unknown\n"
        + "Average rating: Not rated yet\n" + "Type: Musical\n"
        + "Length: Unknown\n"+ "Best song title: Unknown", musical1.toString());
  }

  @Test void editTest()
  {
    Musical musical1 = new Musical("The Wizard of Oz");
    musical1.addRating(1);
    musical1.addRating(10);
    assertEquals(5.5, musical1.getAverageRating());

    Musical musical2 = new Musical("Lion King", "Roger Allers and Rob Minkoff", new Date(24, 6, 1994),
        new ArrayList<Genre>(List.of(Genre.ADVENTURE, Genre.DRAMA)),
        new Time(1, 28, 24), "Circle of Life");

    assertThrows(IllegalArgumentException.class, () -> musical1.edit(null));

    assertDoesNotThrow(() -> musical1.edit(musical2));
    assertEquals("Lion King", musical1.getTitle());
    assertEquals("Roger Allers and Rob Minkoff", musical1.getAuthor());
    assertEquals("24.06.1994", musical1.getProductionDateToString());
    assertEquals("Adventure, Drama", musical1.getGenresToString());
    assertEquals("01:28:24", musical1.getLengthToString());
    assertEquals("Circle of Life", musical1.getBestSongTitle());
    assertEquals(5.5, musical1.getAverageRating());
  }

  @Test void equalsTest()
  {
    Musical musical = new Musical("Lion King", "Roger Allers and Rob Minkoff", new Date(24, 6, 1994),
        new ArrayList<Genre>(List.of(Genre.ADVENTURE, Genre.DRAMA)),
        new Time(1, 28, 24), "Circle of Life");

    Musical musicalEqual = new Musical("Lion King", "Roger Allers and Rob Minkoff", new Date(24, 6, 1994),
        new ArrayList<Genre>(List.of(Genre.ADVENTURE, Genre.DRAMA)),
        new Time(1, 28, 24), "Circle of Life");

    Musical musicalOtherBestSongTitle = new Musical("Lion King", "Roger Allers and Rob Minkoff", new Date(24, 6, 1994),
        new ArrayList<Genre>(List.of(Genre.ADVENTURE, Genre.DRAMA)),
        new Time(1, 28, 24), "Square of Death");

    Musical musicalOtherLength = new Musical("Lion King", "Roger Allers and Rob Minkoff", new Date(24, 6, 1994),
        new ArrayList<Genre>(List.of(Genre.ADVENTURE, Genre.DRAMA)),
        new Time(2, 0, 0), "Circle of Life");

    assertTrue(musical.equals(musical));
    assertTrue(musical.equals(musicalEqual));
    assertFalse(musical.equals(musicalOtherBestSongTitle));
    assertFalse(musical.equals(musicalOtherLength));
    assertFalse(musical.equals(null));
  }
}
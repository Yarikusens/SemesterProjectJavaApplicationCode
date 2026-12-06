package model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SeriesTest
{
  @Test void nonNegativeNumberOfSeasonsTest() {
    Series series1 = new Series("Wayne", "Shawn Simmons", new Date(16, 1, 2019),
        new ArrayList<Genre>(List.of(Genre.COMEDY, Genre.THRILLER, Genre.ADVENTURE)), 2);
    assertThrows(IllegalArgumentException.class, () -> series1.setNumberOfSeasons(-1));
    assertEquals(2, series1.getNumberOfSeasons());
    assertDoesNotThrow(() -> series1.setNumberOfSeasons(1));
    assertEquals(1, series1.getNumberOfSeasons());
    assertDoesNotThrow(() -> series1.setNumberOfSeasons(0));
    assertEquals(0, series1.getNumberOfSeasons());
  }

  @Test void getNumberOfSeasonsToStringTest()
  {
    Series series1 = new Series("Wayne", "Shawn Simmons", new Date(16, 1, 2019),
        new ArrayList<Genre>(List.of(Genre.COMEDY, Genre.THRILLER, Genre.ADVENTURE)), 2);
    assertEquals("2", series1.getNumberOfSeasonsToString());
    series1.setNumberOfSeasons(0);
    assertEquals("Unknown", series1.getNumberOfSeasonsToString());
  }

  @Test void toStringTest(){
    Series series1 = new Series("Wayne", "Shawn Simmons", new Date(16, 1, 2019),
        new ArrayList<Genre>(List.of(Genre.COMEDY, Genre.THRILLER, Genre.ADVENTURE)), 2);
    assertEquals("Title: Wayne\n" + "Author: Shawn Simmons\n"
        + "Production Date: 16.01.2019\n" + "Genres: Comedy, Thriller, Adventure\n"
        + "Average rating: Not rated yet\n" + "Type: Series\n"
        + "Number of seasons: 2", series1.toString());

    series1 = new Series("Wayne");
    assertEquals("Title: Wayne\n" + "Author: Unknown\n"
        + "Production Date: Unknown\n" + "Genres: Unknown\n"
        + "Average rating: Not rated yet\n" + "Type: Series\n"
        + "Number of seasons: Unknown", series1.toString());
  }

  @Test void editTest()
  {
    Series series1 = new Series("Mr Inbetween");
    series1.addRating(1);
    series1.addRating(10);
    assertEquals(5.5, series1.getAverageRating());

    Series series2 = new Series("Wayne", "Shawn Simmons", new Date(16, 1, 2019),
        new ArrayList<Genre>(List.of(Genre.COMEDY, Genre.THRILLER, Genre.ADVENTURE)), 2);

    assertThrows(IllegalArgumentException.class, () -> series1.edit(null));

    assertDoesNotThrow(() -> series1.edit(series2));
    assertEquals("Wayne", series1.getTitle());
    assertEquals("Shawn Simmons", series1.getAuthor());
    assertEquals("16.01.2019", series1.getProductionDateToString());
    assertEquals("Comedy, Thriller, Adventure", series1.getGenresToString());
    assertEquals(2, series1.getNumberOfSeasons());
    assertEquals(5.5, series1.getAverageRating());
  }

  @Test void equalsTest()
  {
    Series series = new Series("Wayne", "Shawn Simmons", new Date(16, 1, 2019),
        new ArrayList<Genre>(List.of(Genre.COMEDY, Genre.THRILLER, Genre.ADVENTURE)), 2);

    Series seriesEqual = new Series("Wayne", "Shawn Simmons", new Date(16, 1, 2019),
        new ArrayList<Genre>(List.of(Genre.COMEDY, Genre.THRILLER, Genre.ADVENTURE)), 2);

    Series seriesOtherNumberOfSeasons = new Series("Wayne", "Shawn Simmons", new Date(16, 1, 2019),
        new ArrayList<Genre>(List.of(Genre.COMEDY, Genre.THRILLER, Genre.ADVENTURE)), 5);

    assertTrue(series.equals(series));
    assertTrue(series.equals(seriesEqual));
    assertFalse(series.equals(seriesOtherNumberOfSeasons));
    assertFalse(series.equals(null));
  }
}
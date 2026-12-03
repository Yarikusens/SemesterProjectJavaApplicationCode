package model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {

  @Test void nonNegativeNumberOfPagesTest() {
    Book book1 = new Book("Atomic Habits", "James Clear", new Date(16, 10, 2018),
        new ArrayList<Genre>(List.of(Genre.SELF_HELP, Genre.NON_FICTION)), 320);
    assertThrows(IllegalArgumentException.class, () -> book1.setNumberOfPages(-1));
    assertEquals(320, book1.getNumberOfPages());
    assertDoesNotThrow(() -> book1.setNumberOfPages(1));
    assertEquals(1, book1.getNumberOfPages());
    assertDoesNotThrow(() -> book1.setNumberOfPages(0));
    assertEquals(0, book1.getNumberOfPages());
  }

  @Test void getNumberOfPagesToStringTest()
  {
    Book book1 = new Book("Atomic Habits", "James Clear", new Date(16, 10, 2018),
        new ArrayList<Genre>(List.of(Genre.SELF_HELP, Genre.NON_FICTION)), 320);
    assertEquals("320", book1.getNumberOfPagesToString());
    book1.setNumberOfPages(0);
    assertEquals("No number of pages is added", book1.getNumberOfPagesToString());
  }

  @Test void toStringTest(){
    Book book1 = new Book("Atomic Habits", "James Clear", new Date(16, 10, 2018),
        new ArrayList<Genre>(List.of(Genre.SELF_HELP, Genre.NON_FICTION)), 320);
    assertEquals("Title: Atomic Habits\n" + "Author: James Clear\n"
        + "Production Date: 16.10.2018\n" + "Genres: \n" + " - Self-help\n"
        + " - Non-fiction\n" + "Average rating: Not rated yet\n" + "Type: Book\n"
        + "Number of pages: 320", book1.toString());

    book1 = new Book("Atomic Habits");
    assertEquals("Title: Atomic Habits\n" + "Author: No author added\n"
        + "Production Date: No production date is added\n" + "Genres: No genres added\n"
        + "Average rating: Not rated yet\n" + "Type: Book\n"
        + "Number of pages: No number of pages is added", book1.toString());
  }

  @Test void editTest()
  {
    Book book1 = new Book("The Sicilian");
    book1.addRating(1);
    book1.addRating(10);
    assertEquals(5.5, book1.getAverageRating());

    Book book2 = new Book("Atomic Habits", "James Clear", new Date(16, 10, 2018),
        new ArrayList<Genre>(List.of(Genre.SELF_HELP, Genre.NON_FICTION)), 320);

    assertThrows(IllegalArgumentException.class, () -> book1.edit(null));

    assertDoesNotThrow(() -> book1.edit(book2));
    assertEquals("Atomic Habits", book1.getTitle());
    assertEquals("James Clear", book1.getAuthor());
    assertEquals("16.10.2018", book1.getProductionDateToString());
    assertEquals("\n" + " - Self-help\n" + " - Non-fiction", book1.getGenresToString());
    assertEquals(320, book1.getNumberOfPages());
    assertEquals(5.5, book1.getAverageRating());
  }
}

package model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {

  @Test void nonNegativeNumberofPagesValidation() {
    Book book1 = new Book("Atomic Habits", "James Clear", new Date(1, 1, 1), new ArrayList<Genre>(
        List.of(Genre.ADVENTURE, Genre.CRIME, Genre.DRAMA)), 256);
    assertThrows(IllegalArgumentException.class, () -> book1.setNumberOfPages(-1));
    assertDoesNotThrow(() -> book1.setNumberOfPages(1));
  }

  @Test void displayingBookInformationWithStringsValidation(){
    Book book1 = new Book("Atomic Habits", "James Clear", new Date(1, 1, 1), new ArrayList<Genre>(List.of(Genre.ADVENTURE, Genre.CRIME, Genre.DRAMA)), 256);
    assertEquals("256", book1.getNumberOfPagesToString());
    book1.setNumberOfPages(0);
    assertEquals("No number of pages is added", book1.getNumberOfPagesToString());
    assertEquals("Title: Atomic Habits\n" + "Author: James Clear\n"
        + "Production Date: 01.01.1\n" + "Genres: \n" + " - Adventure\n"
        + " - Crime\n" + " - Drama\n" + "Average rating: 0.0\n" + "Type: Book\n"
        + "Number of pages: No number of pages is added", book1.toString());
  }
}

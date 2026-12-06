package model;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RecordTest
{
  @Test void setReview(){
    Date watchdate= new Date(10,05,2020);
    ContentUnit unit= new Book("Hobbit");
    Record record= new Record("Nice songs!", 5, watchdate, unit);
    assertDoesNotThrow(()-> record.setReview("Hi"));
    assertEquals("Hi", record.getReview());
    assertThrows(IllegalArgumentException.class,()-> record.setReview(null));
    assertThrows(IllegalArgumentException.class,()-> record.setReview(""));
    assertThrows(IllegalArgumentException.class,()-> record.setReview(" "));
  }

  @Test void setRating()
  {
    Date watchdate= new Date(10,05,2020);
    ContentUnit unit= new Book("Hobbit");
    Record record= new Record("Nice songs!", 5, watchdate, unit);
    assertDoesNotThrow(()->record.setRating(1));
    assertDoesNotThrow(()->record.setRating(10));
    assertEquals(10, record.getRating());
    assertThrows(IllegalArgumentException.class,()->record.setRating(0));
    assertThrows(IllegalArgumentException.class,()->record.setRating(11));
  }

  @Test void setWatchDate()
  {
    Date watchdate= new Date(10,05,2020);
    ContentUnit unit= new Book("Hobbit");
    Record record= new Record("Nice songs!", 5, watchdate, unit);
    assertDoesNotThrow(()->record.setWatchDate(new Date(11,04,2019)));
    assertEquals("11.04.2019", record.getWatchDate().toString());
    assertThrows(IllegalArgumentException.class,()->record.setWatchDate(null));
  }

  @Test void setContentUnit()
  {
    Date watchdate= new Date(10,05,2020);
    ContentUnit unit= new Book("Hobbit");
    Record record= new Record("Nice songs!", 5, watchdate, unit);
    assertDoesNotThrow(()->record.setContentUnit(new Book("Harry Potter")));
    assertEquals("Title: Harry Potter\n" + "Author: Unknown\n"
        + "Production Date: Unknown\n" + "Genres: Unknown\n"
        + "Average rating: Not rated yet\n" + "Type: Book\n"
        + "Number of pages: Unknown", record.getContentUnit().toString());
    assertThrows(IllegalArgumentException.class,()->record.setContentUnit(null));
  }

  @Test void edit()
  {
    Date watchdate= new Date(10,05,2020);
    ContentUnit unit= new Book("Hobbit");
    Record record= new Record("Nice songs!", 5, watchdate, unit);

    Date watchdate1= new Date(12,11,2021);
    ContentUnit unit1= new Book("Harry Potter");
    Record record1= new Record("Nice title!", 5, watchdate1, unit1);

    assertThrows(IllegalArgumentException.class,()->record.edit(null));

    assertDoesNotThrow(()->record.edit(record1));
    assertEquals("Nice title!", record.getReview());
    assertEquals(5, record.getRating());
    assertEquals("12.11.2021", record.getWatchDate().toString());
    assertEquals("Title: Harry Potter\n" + "Author: Unknown\n"
        + "Production Date: Unknown\n" + "Genres: Unknown\n"
        + "Average rating: Not rated yet\n" + "Type: Book\n"
        + "Number of pages: Unknown", record.getContentUnit().toString());
  }

  @Test void equalsTest()
  {
    Record record = new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit"));

    Record recordEqual = new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit"));

    Record recordOtherReview = new Record("Bad lines!", 5, new Date(10,5,2020), new Book("Hobbit"));
    Record recordOtherRating = new Record("Nice songs!", 10, new Date(10,5,2020), new Book("Hobbit"));
    Record recordOtherWatchDate = new Record("Nice songs!", 5, new Date(1,1,2000), new Book("Hobbit"));
    Record recordOtherContentUnit = new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Harry Potter"));

    assertTrue(record.equals(record));
    assertTrue(record.equals(recordEqual));
    assertFalse(record.equals(recordOtherReview));
    assertFalse(record.equals(recordOtherRating));
    assertFalse(record.equals(recordOtherWatchDate));
    assertFalse(record.equals(recordOtherContentUnit));
    assertFalse(record.equals(null));
  }
}
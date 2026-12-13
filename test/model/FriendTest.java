package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FriendTest
{
  @Test void setUsernameTest()
  {
    Friend friend = new Friend("Vladislav");
    assertDoesNotThrow(() -> friend.setUsername("Yaroslav"));
    assertEquals("Yaroslav", friend.getUsername());
    assertThrows(IllegalArgumentException.class, () -> friend.setUsername(null));
    assertThrows(IllegalArgumentException.class, () -> friend.setUsername(""));
    assertThrows(IllegalArgumentException.class, () -> friend.setUsername(" "));
  }

  @Test void editTest()
  {
    Friend friend1 = new Friend("Yaroslav");
    Friend friend2 = new Friend("Vladislav");

    assertThrows(IllegalArgumentException.class, () -> friend1.edit(null));

    assertDoesNotThrow(() -> friend1.edit(friend2));
    assertEquals("Vladislav", friend1.getUsername());
  }

  @Test void getRecordTest()
  {
    Friend friend = new Friend("Bob");

    Record record1 = new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit"));
    Record record2 = new Record("Nice title!", 10, new Date(12,11,2021), new Book("Harry Potter"));
    friend.addRecord(record1);
    friend.addRecord(record2);

    assertDoesNotThrow(() -> friend.getRecord(0));
    assertEquals(record1, friend.getRecord(0));
    assertDoesNotThrow(() -> friend.getRecord(1));
    assertEquals(record2, friend.getRecord(1));

    assertThrows(IllegalArgumentException.class, () -> friend.getRecord(-1));
    assertThrows(IllegalArgumentException.class, () -> friend.getRecord(2));
    assertThrows(IllegalArgumentException.class, () -> friend.getRecord(3));
  }

  @Test void addRecordTest()
  {
    Friend friend = new Friend("Bob");

    Record record1 = new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit"));
    Record record2 = new Record("Nice title!", 10, new Date(12,11,2021), new Book("Harry Potter"));

    assertDoesNotThrow(() -> friend.addRecord(record1));
    assertEquals(1, friend.getRecords().size());
    assertEquals("Nice songs!", friend.getRecords().get(0).getReview());
    assertEquals(5, friend.getRecords().get(0).getRating());
    assertEquals("10.05.2020", friend.getRecords().get(0).getWatchDate().toString());
    assertEquals("Hobbit", friend.getRecords().get(0).getContentUnit().getTitle());

    assertDoesNotThrow(() -> friend.addRecord(record2));
    assertEquals(2, friend.getRecords().size());
    assertEquals("Nice title!", friend.getRecords().get(1).getReview());
    assertEquals(10, friend.getRecords().get(1).getRating());
    assertEquals("12.11.2021", friend.getRecords().get(1).getWatchDate().toString());
    assertEquals("Harry Potter", friend.getRecords().get(1).getContentUnit().getTitle());

    assertThrows(IllegalArgumentException.class, () -> friend.addRecord(null));
  }

  @Test void ratingSystemOnContentUnitTest()
  {
    Friend friend1 = new Friend("Bob");
    Friend friend2 = new Friend("Bob");
    Friend friend3 = new Friend("Bob");

    ContentUnit unit = new Book("Hobbit");

    friend1.addRecord(new Record("Nice songs!", 2, new Date(10,5,2020), unit));
    friend2.addRecord(new Record("Nice songs!", 4, new Date(10,5,2020), unit));
    friend3.addRecord(new Record("Nice songs!", 5, new Date(10,5,2020), unit));

    assertEquals(3.7, unit.getAverageRating());

    friend3.removeRecord(new Record("Nice songs!", 5, new Date(10,5,2020), unit));

    assertEquals(3, unit.getAverageRating());
  }

  @Test void editRecordTest()
  {
    Friend friend = new Friend("Bob");

    Record record1 = new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit"));

    friend.addRecord(record1);

    Record record2 = new Record("Nice title!", 5, new Date(10,5,2020), new Book("Hobbit"));
    Record record3 = new Record("OTHER REVIEW!", 1, new Date(10,5,2021), new Book("Hobbit1"));

    assertThrows(IllegalArgumentException.class, () -> friend.editRecord(null, record2));
    assertThrows(IllegalArgumentException.class, () -> friend.editRecord(record2, record3));

    assertDoesNotThrow(() -> friend.editRecord(record1, record2));
    assertEquals("Nice title!", friend.getRecord(0).getReview());
  }

  @Test void removeRecordTest()
  {
    Friend friend = new Friend("Bob");

    Record record1 = new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit"));
    Record record2 = new Record("Nice title!", 10, new Date(12,11,2021), new Book("Harry Potter"));
    Record record3 = new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit"));

    assertDoesNotThrow(() -> friend.addRecord(record1));
    assertDoesNotThrow(() -> friend.addRecord(record2));
    assertEquals(2, friend.getRecords().size());

    assertDoesNotThrow(() -> friend.removeRecord(record3));
    assertEquals(1, friend.getRecords().size());
    assertEquals("Nice title!", friend.getRecords().get(0).getReview());
    assertEquals(10, friend.getRecords().get(0).getRating());
    assertEquals("12.11.2021", friend.getRecords().get(0).getWatchDate().toString());
    assertEquals("Harry Potter", friend.getRecords().get(0).getContentUnit().getTitle());

    assertThrows(IllegalArgumentException.class, () -> friend.removeRecord(null));
  }

  @Test void equalsTest()
  {
    Record record1 = new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit"));
    Record record2 = new Record("Nice title!", 10, new Date(12,11,2021), new Book("Harry Potter"));
    Record record3 = new Record("Nice songs!", 5, new Date(10,5,2020), new Book("Hobbit"));

    Friend friend = new Friend("Bob");
    friend.addRecord(record1);
    friend.addRecord(record2);
    friend.addRecord(record3);

    Friend friendEqual = new Friend("Bob");
    friendEqual.addRecord(record1);
    friendEqual.addRecord(record2);
    friendEqual.addRecord(record3);

    Friend friendOtherName = new Friend("Robert");
    friendOtherName.addRecord(record1);
    friendOtherName.addRecord(record2);
    friendOtherName.addRecord(record3);

    Friend friendOtherRecords = new Friend("Bob");
    friendOtherRecords.addRecord(record1);

    Friend friendNoRecords = new Friend("Bob");

    assertTrue(friend.equals(friend));
    assertTrue(friend.equals(friendEqual));
    assertFalse(friend.equals(friendOtherName));
    assertFalse(friend.equals(friendOtherRecords));
    assertFalse(friend.equals(friendNoRecords));
    assertFalse(friend.equals(null));
  }
}
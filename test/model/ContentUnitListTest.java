package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContentUnitListTest
{
  @Test void getContentUnitTest()
  {
    ContentUnitList contentUnitList = new ContentUnitList();

    ContentUnit unit1 = new Book("Hobbit");
    ContentUnit unit2 = new Book("Harry Potter");
    contentUnitList.addContentUnit(unit1);
    contentUnitList.addContentUnit(unit2);

    assertDoesNotThrow(() -> contentUnitList.getContentUnit(0));
    assertEquals(unit1, contentUnitList.getContentUnit(0));
    assertDoesNotThrow(() -> contentUnitList.getContentUnit(1));
    assertEquals(unit2, contentUnitList.getContentUnit(1));

    assertThrows(IllegalArgumentException.class, () -> contentUnitList.getContentUnit(-1));
    assertThrows(IllegalArgumentException.class, () -> contentUnitList.getContentUnit(2));
    assertThrows(IllegalArgumentException.class, () -> contentUnitList.getContentUnit(3));
  }

  @Test void addContentUnitTest()
  {
    ContentUnitList contentUnitList = new ContentUnitList();

    ContentUnit unit1 = new Book("Hobbit");
    ContentUnit unit2 = new Book("Harry Potter");
    ContentUnit unit3 = new Book("Harry Potter");

    assertThrows(IllegalArgumentException.class, () -> contentUnitList.addContentUnit(null));

    assertDoesNotThrow(() -> contentUnitList.addContentUnit(unit1));
    assertDoesNotThrow(() -> contentUnitList.addContentUnit(unit2));

    assertThrows(IllegalArgumentException.class, () -> contentUnitList.addContentUnit(unit3));

    assertEquals(unit1, contentUnitList.getContentUnit(0));
    assertEquals(unit2, contentUnitList.getContentUnit(1));
  }

  @Test void removeContentUnitTest()
  {
    ContentUnitList contentUnitList = new ContentUnitList();

    ContentUnit unit1 = new Book("Hobbit");
    ContentUnit unit2 = new Book("Harry Potter");
    ContentUnit unit3 = new Book("Hobbit");

    assertThrows(IllegalArgumentException.class, () -> contentUnitList.removeContentUnit(null));

    contentUnitList.addContentUnit(unit1);
    assertEquals(unit1, contentUnitList.getContentUnit(0));
    contentUnitList.addContentUnit(unit2);
    assertEquals(unit2, contentUnitList.getContentUnit(1));

    contentUnitList.removeContentUnit(unit3);
    assertEquals(unit2, contentUnitList.getContentUnit(0));
  }

  @Test void editContentUnitTest()
  {
    ContentUnitList contentUnitList = new ContentUnitList();

    ContentUnit unit1 = new Book("Hobbit");
    contentUnitList.addContentUnit(unit1);
    ContentUnit unit2 = new Book("Harry Potter");
    ContentUnit unit3 = new Book("Parry Hotter");

    assertThrows(IllegalArgumentException.class, () -> contentUnitList.editContentUnit(null, unit2));
    assertThrows(IllegalArgumentException.class, () -> contentUnitList.editContentUnit(unit2, unit3));

    assertDoesNotThrow(() -> contentUnitList.editContentUnit(unit1, unit2));
    assertEquals(new Book("Harry Potter"), contentUnitList.getContentUnit(0));
  }
}
package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContentUnitListTest
{

  @Test void addContentUnit() {
    ContentUnitList list = new ContentUnitList();
    ContentUnit unit1 = new ContentUnit("Harry Potter");
    assertDoesNotThrow(()-> list.addContentUnit(unit1));

    ContentUnit unit2 = null;
    assertThrows(IllegalArgumentException.class, ()-> list.addContentUnit(unit2));

  }
}
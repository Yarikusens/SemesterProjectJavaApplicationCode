package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DateTest
{
  @Test void gettersTest()
  {
    Date date = new Date(1, 2, 3);
    assertEquals(1, date.getDay());
    assertEquals(2, date.getMonth());
    assertEquals(3, date.getYear());
  }

  @Test void positiveYearValidation()
  {
    assertThrows(IllegalArgumentException.class, () -> new Date(1, 1, -1));
    assertThrows(IllegalArgumentException.class, () -> new Date(1, 1, 0));
    assertDoesNotThrow(() -> new Date(1, 1, 1));
  }

  @Test void positiveMonthValidation()
  {
    assertThrows(IllegalArgumentException.class, () -> new Date(1, -1, 1));
    assertThrows(IllegalArgumentException.class, () -> new Date(1, 0, 1));
    assertDoesNotThrow(() -> new Date(1, 1, 1));
  }

  @Test void nonHighMonthValidation()
  {
    assertDoesNotThrow(() -> new Date(1, 11, 1));
    assertDoesNotThrow(() -> new Date(1, 12, 1));
    assertThrows(IllegalArgumentException.class, () -> new Date(1, 13, 1));
  }

  @Test void positiveDayValidation()
  {
    assertThrows(IllegalArgumentException.class, () -> new Date(-1, 1, 1));
    assertThrows(IllegalArgumentException.class, () -> new Date(0, 1, 1));
    assertDoesNotThrow(() -> new Date(1, 1, 1));
  }

  @Test void nonHighDayValidation()
  {
    assertDoesNotThrow(() -> new Date(30, 1, 1));
    assertDoesNotThrow(() -> new Date(31, 1, 1));
    assertThrows(IllegalArgumentException.class, () -> new Date(32, 1, 1));
  }

  @Test void dayInFebruaryValidation()
  {
    assertDoesNotThrow(() -> new Date(28, 2, 2001));
    assertDoesNotThrow(() -> new Date(29, 2, 2000));
    assertThrows(IllegalArgumentException.class, () -> new Date(29, 2, 2001));
    assertThrows(IllegalArgumentException.class, () -> new Date(30, 2, 2000));
  }

  @Test void dayInRegularMonthsValidation()
  {
    assertDoesNotThrow(() -> new Date(31, 1, 1));
    assertThrows(IllegalArgumentException.class, () -> new Date(32, 1, 1));

    assertDoesNotThrow(() -> new Date(31, 3, 1));
    assertThrows(IllegalArgumentException.class, () -> new Date(32, 3, 1));

    assertDoesNotThrow(() -> new Date(30, 4, 1));
    assertThrows(IllegalArgumentException.class, () -> new Date(31, 4, 1));

    assertDoesNotThrow(() -> new Date(31, 5, 1));
    assertThrows(IllegalArgumentException.class, () -> new Date(32, 5, 1));

    assertDoesNotThrow(() -> new Date(30, 6, 1));
    assertThrows(IllegalArgumentException.class, () -> new Date(31, 6, 1));

    assertDoesNotThrow(() -> new Date(31, 7, 1));
    assertThrows(IllegalArgumentException.class, () -> new Date(32, 7, 1));

    assertDoesNotThrow(() -> new Date(31, 8, 1));
    assertThrows(IllegalArgumentException.class, () -> new Date(32, 8, 1));

    assertDoesNotThrow(() -> new Date(30, 9, 1));
    assertThrows(IllegalArgumentException.class, () -> new Date(31, 9, 1));

    assertDoesNotThrow(() -> new Date(31, 10, 1));
    assertThrows(IllegalArgumentException.class, () -> new Date(32, 10, 1));

    assertDoesNotThrow(() -> new Date(30, 11, 1));
    assertThrows(IllegalArgumentException.class, () -> new Date(31, 11, 1));

    assertDoesNotThrow(() -> new Date(31, 12, 1));
    assertThrows(IllegalArgumentException.class, () -> new Date(32, 12, 1));
  }

  @Test void nonFutureDateValidation()
  {
    assertThrows(IllegalArgumentException.class, () -> new Date(1, 1, 3000));
  }

  @Test void toStringTest()
  {
    assertEquals("01.01.1", (new Date(1, 1, 1)).toString());
    assertEquals("01.01.2000", (new Date(1, 1, 2000)).toString());
    assertEquals("16.12.2000", (new Date(16, 12, 2000)).toString());
  }

  @Test void nowTest()
  {
    java.util.Date today = new java.util.Date();
    assertEquals(today.getDate(), Date.today().getDay());
    assertEquals(today.getMonth() + 1, Date.today().getMonth());
    assertEquals(today.getYear() + 1900, Date.today().getYear());
  }

  @Test void equalsTest()
  {
    Date date = new Date(1, 1, 2000);

    Date dateEqual = new Date(1, 1, 2000);
    Date dateOtherDay = new Date(2, 1, 2000);
    Date dateOtherMonth = new Date(1, 2, 2000);
    Date dateOtherYear = new Date(1, 1, 2001);

    assertTrue(date.equals(dateEqual));
    assertFalse(date.equals(dateOtherDay));
    assertFalse(date.equals(dateOtherMonth));
    assertFalse(date.equals(dateOtherYear));
    assertFalse(date.equals(null));
  }
}
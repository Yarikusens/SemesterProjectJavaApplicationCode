package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TimeTest
{
  @Test void notNegativeTimeValidation(){
    assertThrows(IllegalArgumentException.class, () -> new Time(1, 1, -1));
    assertThrows(IllegalArgumentException.class, () -> new Time(-1, 1, 1));
    assertThrows(IllegalArgumentException.class, () -> new Time(1, -1, 1));
    assertDoesNotThrow(()-> new Time(1, 1, 1));
  }

  @Test void timeAbove59Validation(){
    assertThrows(IllegalArgumentException.class, () -> new Time(1, 1, 60));
    assertThrows(IllegalArgumentException.class, () -> new Time(1, 60, 1));
    assertDoesNotThrow( () -> new Time(100, 1, 1));
    assertDoesNotThrow(()-> new Time(59, 59, 59));
  }

  @Test void constructorsTest()
  {
    Time time1 = new Time(3723);
    assertEquals(1, time1.getHours());
    assertEquals(2, time1.getMinutes());
    assertEquals(3, time1.getSeconds());
    assertEquals(3723, time1.getTotalSeconds());

    time1 = new Time(1, 2, 3);
    assertEquals(1, time1.getHours());
    assertEquals(2, time1.getMinutes());
    assertEquals(3, time1.getSeconds());
    assertEquals(3723, time1.getTotalSeconds());
  }
}
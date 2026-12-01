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




}
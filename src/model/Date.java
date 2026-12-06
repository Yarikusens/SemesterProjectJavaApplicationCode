package model;

import java.time.LocalDate;

public class Date
{
  private int day;
  private int month;
  private int year;

  public Date(int day, int month, int year)
  {
    set(day, month, year);
  }

  public void set(int day, int month, int year)
  {
    if (year <= 0)
      throw new IllegalArgumentException("Year must be positive!");

    if (month <= 0)
      throw new IllegalArgumentException("Month must be positive!");
    if (month > 12)
      throw new IllegalArgumentException("Month cannot be higher than 12!");

    if (day <= 0)
      throw new IllegalArgumentException("Day must be positive!");
    if (day > 31)
      throw new IllegalArgumentException("Day cannot be higher than 31!");
    if (day > 29 && month == 2)
      throw new IllegalArgumentException("February cannot have more than 29 days!");
    if (day > 28 && month == 2 && !((year % 4 == 0) && (year % 100 != 0) || (year % 400 == 0)))
      throw new IllegalArgumentException("February cannot have more than 28 days in a non-leap year!");
    if (day > 30 && (month == 4 || month == 6 || month == 9 || month == 11))
      throw new IllegalArgumentException("This month has only 29 days!");

    if (LocalDate.now().isBefore(LocalDate.of(year, month, day)))
      throw new IllegalArgumentException("Day cannot be in the future");

    this.day = day;
    this.month = month;
    this.year = year;
  }

  public int getDay()
  {
    return day;
  }

  public int getMonth()
  {
    return month;
  }

  public int getYear()
  {
    return year;
  }

  @Override
  public String toString()
  {
    return String.format("%02d.%02d.%d", day, month, year);
  }

  public static Date now()
  {
    LocalDate today = LocalDate.now();
    return new Date(today.getDayOfMonth(), today.getMonthValue(), today.getYear());
  }

  @Override
  public boolean equals(Object obj)
  {
    if (obj instanceof Date other)
      return this.day == other.day && this.month == other.month && this.year == other.year;
    return false;
  }
}

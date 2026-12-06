package model;

public class Time
{
  private int totalSeconds;

  public Time(int totalSeconds){
    if (totalSeconds < 0)
      throw new IllegalArgumentException("TotalSeconds cannot be negative! ");
    this.totalSeconds = totalSeconds;
  }

  public Time(int hour, int minute, int second){
    if (hour < 0)
      throw new IllegalArgumentException("Hours cannot be negative! ");
    if (minute < 0 || minute > 59)
      throw new IllegalArgumentException("Minutes must be between 0 and 59, inclusive! ");
    if (second < 0 || second > 59)
      throw new IllegalArgumentException("Seconds must be between 0 and 59, inclusive! ");
    this.totalSeconds = hour*3600 + minute*60 + second;
  }

  public int getTotalSeconds() {
    return totalSeconds;
  }

  public int getHours() {
    return getTotalSeconds() / 3600;
  }

  public int getMinutes() {
    return (getTotalSeconds() % 3600)/60;
  }

  public int getSeconds() {
    return getTotalSeconds() % 60;
  }

  @Override
  public String toString() {
    if (getSeconds() == 0)
      return String.format("%02d:%02d", getHours(), getMinutes());
    return String.format("%02d:%02d:%02d", getHours(), getMinutes(), getSeconds());
  }

  @Override
  public boolean equals(Object obj)
  {
    if (obj instanceof Time other)
    {
      return this.totalSeconds == other.getTotalSeconds();
    }
    return false;
  }
}
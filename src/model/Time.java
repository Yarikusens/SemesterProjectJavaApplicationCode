package model;

public class Time
{
  private int totalSeconds;

  public Time(int totalSeconds){
    validate(totalSeconds);
    this.totalSeconds = totalSeconds;
  }

  public Time(int hour, int minute, int second){
    if (hour < 0)
      throw new IllegalArgumentException("Hours cannot be negative! ");
    validate(minute);
    validate(second);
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

  public String toString() {
    if (getSeconds() == 0)
      return String.format("%02d:%02d", getHours(), getMinutes());
    return String.format("%02d:%02d:%02d", getHours(), getMinutes(), getSeconds());
  }


  private void validate(int integer){
    if (integer < 0)
      throw new IllegalArgumentException("No number can be negative! ");
    if (integer > 59)
      throw new IllegalArgumentException("No number can be above 59! ");
  }
}
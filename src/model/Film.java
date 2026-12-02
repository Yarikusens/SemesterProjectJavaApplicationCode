package model;

import java.util.ArrayList;

public class Film extends ContentUnit
{
  private Time length;

  public Film(String title, String author, Date productionDate, ArrayList<Genre> genres, Time length)
  {
    super(title, author, productionDate, genres);
    setLength(length);
  }

  public Film(String title)
  {
    super(title);
    setLength(null);
  }

  public Time getLength()
  {
    return length;
  }

  public String getLengthToString()
  {
    return length == null ? "No length is added" : length.toString();
  }

  public void setLength(Time length)
  {
    this.length = length;
  }

  public String toString()
  {
    return super.toString() + "\nType: " + getType() + "\nLength: " + getLengthToString();
  }

  public String getType()
  {
    return "Film";
  }
}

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
    return length == null ? "Unknown" : length.toString();
  }

  public void setLength(Time length)
  {
    this.length = length;
  }

  @Override
  public String toString()
  {
    return super.toString() + "\nType: " + getType() + "\nLength: " + getLengthToString();
  }

  @Override
  public String getType()
  {
    return "Film";
  }

  @Override
  public void edit(ContentUnit newVersion)
  {
    if (newVersion == null)
      throw new IllegalArgumentException("NewVersion cannot be null!");

    setTitle(newVersion.getTitle());
    setAuthor(newVersion.getAuthor());
    setProductionDate(newVersion.getProductionDate());
    setGenres(newVersion.getGenres());
    setLength(((Film)newVersion).getLength());
  }

  @Override
  public boolean equals(Object obj)
  {
    if (obj instanceof Film other)
      return super.equals(other) && this.length.equals(other.length);
    return false;
  }
}

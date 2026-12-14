package model;

import java.util.ArrayList;

public class Musical extends ContentUnit
{
  private String bestSongTitle;
  private Time length;

  public Musical(String title, String author, Date productionDate, ArrayList<Genre> genres, Time length, String bestSongTitle)
  {
    super(title, author, productionDate, genres);
    setLength(length);
    setBestSongTitle(bestSongTitle);
  }

  public Musical(String title)
  {
    super(title);
    setLength(null);
    setBestSongTitle(null);
  }

  public String getBestSongTitle()
  {
    return bestSongTitle;
  }

  public Time getLength()
  {
    return length;
  }

  public String getLengthToString()
  {
    return length == null ? "Unknown" : length.toString();
  }

  public void setBestSongTitle(String bestSongTitle)
  {
    this.bestSongTitle = bestSongTitle;
    if(bestSongTitle == null || bestSongTitle.isBlank())
      this.bestSongTitle = "Unknown";
  }

  public void setLength(Time length)
  {
    this.length = length;
  }

  @Override
  public String toString()
  {
    return super.toString() + "\nType: " + getType() + "\nLength: " + getLengthToString() + "\nBest song title: " + bestSongTitle;
  }

  @Override
  public String getType()
  {
    return "Musical";
  }

  @Override
  public void edit(ContentUnit newVersion)
  {
    if (newVersion == null)
      throw new IllegalArgumentException("NewVersion cannot be null!");
    if (!(newVersion instanceof Musical))
      throw new IllegalArgumentException("NewVersion is of wrong category!");
    setTitle(newVersion.getTitle());
    setAuthor(newVersion.getAuthor());
    setProductionDate(newVersion.getProductionDate());
    setGenres(new ArrayList<>(newVersion.getGenres()));
    setLength(((Musical)newVersion).getLength());
    setBestSongTitle(((Musical)newVersion).getBestSongTitle());
  }

  @Override
  public boolean equals(Object obj)
  {
    if (obj instanceof Musical other)
      return super.equals(other) && length.equals(other.length) && bestSongTitle.equals(other.bestSongTitle);
    return false;
  }
}

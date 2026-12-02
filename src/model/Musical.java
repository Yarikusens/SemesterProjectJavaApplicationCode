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
    return length == null ? "No length is added" : length.toString();
  }

  public void setBestSongTitle(String bestSongTitle)
  {
    this.bestSongTitle = bestSongTitle;
    if(bestSongTitle == null || bestSongTitle.isBlank())
      this.bestSongTitle = "No best song title added";
  }

  public void setLength(Time length)
  {
    this.length = length;
  }

  public String toString()
  {
    return super.toString() + "\nType: " + getType() + "\nLength: " + getLengthToString() + "\nBest song title: " + bestSongTitle;
  }

  public String getType()
  {
    return "Musical";
  }
}
